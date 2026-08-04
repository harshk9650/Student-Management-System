package com.college.sms.entity;

/**
 * Application roles used for role-based authorization.
 * ADMIN can manage users and roles; USER has standard access to their own profile and CRUD screens.
 */
public enum Role {
    ADMIN,
    USER
}
