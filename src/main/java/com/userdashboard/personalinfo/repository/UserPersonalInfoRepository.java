package com.userdashboard.personalinfo.repository;

import com.userdashboard.personalinfo.entity.UserPersonalInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserPersonalInfoRepository
        extends JpaRepository<UserPersonalInfo, Long> {
}
