package dev.nikhil.rbac.configurations;

import dev.nikhil.rbac.enums.PrivilegeEnum;
import dev.nikhil.rbac.enums.RoleEnum;
import dev.nikhil.rbac.model.Privilege;
import dev.nikhil.rbac.model.Role;
import dev.nikhil.rbac.repository.PrivilegeRepo;
import dev.nikhil.rbac.repository.RoleRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SetupDataLoader implements ApplicationListener<ContextRefreshedEvent> {
    boolean isSetUpDone = false;

    private final PrivilegeRepo privilegeRepo;
    private final RoleRepo roleRepo;

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        if(isSetUpDone) return;
        Privilege p1 = addPrivilege(PrivilegeEnum.READ_PRIVILEGE.toString());
        Privilege p2 = addPrivilege(PrivilegeEnum.WRITE_PRIVILEGE.toString());
        Privilege p3 = addPrivilege(PrivilegeEnum.DELETE_PRIVILEGE.toString());

        addRoles(RoleEnum.USER.toString(), List.of(p1));
        addRoles(RoleEnum.STAFF.toString(), List.of(p1, p2));
        addRoles(RoleEnum.ADMIN.toString(), List.of(p1, p2, p3));

        isSetUpDone= true;
    }

    private void addRoles(String role, List<Privilege> p1) {
        Boolean doExists = roleRepo.existsByName(role);
        if(!doExists){
            Role role1 = new Role();
            role1.setName(role);
            role1.setPrivileges(p1);
            roleRepo.save(role1);
        }
    }

    private Privilege addPrivilege(String privilege) {
        return privilegeRepo.findByName(privilege).orElseGet(()->{
            Privilege privilege1 = new Privilege();
            privilege1.setName(privilege);
            return privilegeRepo.save(privilege1);
        });
    }


}
