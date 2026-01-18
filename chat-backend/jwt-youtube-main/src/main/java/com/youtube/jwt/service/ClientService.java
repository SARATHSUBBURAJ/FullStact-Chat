package com.youtube.jwt.service;

import com.youtube.jwt.dao.UserDao;
import com.youtube.jwt.entity.Clients;
import com.youtube.jwt.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientService {

    @Autowired
    UserDao userDao;

    public List<Clients> getAllUsers(String name, int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        Specification<User> spec = UserSpecification.nameContains(name);

        Page<User> usersPage = userDao.findAll(spec, pageable);

        return usersPage.getContent()
                .stream()
                .map(user -> new Clients(
                        user.getUserId(),
                        user.getUserName(),
                        user.getUserFirstName(),
                        user.getUserLastName()
                ))
                .collect(Collectors.toList());
    }
}
