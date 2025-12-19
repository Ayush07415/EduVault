package com.userdashboard.personalinfo.service;

import com.userdashboard.personalinfo.entity.UserPersonalInfo;
import com.userdashboard.personalinfo.repository.UserPersonalInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserPersonalInfoServiceImpl
        implements UserPersonalInfoService {

    @Autowired
    private UserPersonalInfoRepository repository;

    @Override
    public void saveUserInfo(UserPersonalInfo user) {
        repository.save(user);
    }
}
