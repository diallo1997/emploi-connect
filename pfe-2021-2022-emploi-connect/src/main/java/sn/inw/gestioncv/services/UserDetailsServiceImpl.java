package sn.inw.gestioncv.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.inw.gestioncv.entities.ERole;
import sn.inw.gestioncv.entities.Role;
import sn.inw.gestioncv.entities.User;
import sn.inw.gestioncv.repository.RoleRepository;
import sn.inw.gestioncv.repository.UserRepository;
import sn.inw.gestioncv.security.UserDetailsImpl;

import java.util.Optional;


@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User Not Found with username: " + username));
//LA METHODE DANS UserDetailsImpl
        return UserDetailsImpl.build(user);
    }
}