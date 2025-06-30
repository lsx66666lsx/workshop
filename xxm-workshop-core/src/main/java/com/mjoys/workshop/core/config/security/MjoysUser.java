package com.mjoys.workshop.core.config.security;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * Created by wulynn on 2018-06-22
 */
@Getter
@Setter
public class MjoysUser extends User {

    private static final long serialVersionUID = 420L;


    private Integer  id;

    private Integer status;

    private  Integer roleCode;

    private List<Integer> roles;

    private Set<String> apiPattern;
    private List<Integer> functionIdList;


    public MjoysUser() {
        super("", "", Collections.emptyList());
    }
    public MjoysUser(String username, String password, Collection<? extends GrantedAuthority> authorities) {
        super(username, password, authorities);
    }

    public MjoysUser(String username, String password,Collection<? extends GrantedAuthority> authorities,Integer id, Integer status) {
        this(username, password, authorities);
        this.id = id;
        this.status = status;
    }
    // 修改后的构造器允许空值
    @JsonCreator
    public MjoysUser(@JsonProperty("username") String username,
                @JsonProperty("password") String password,
                @JsonProperty(value = "authorities", required = false) Collection<? extends GrantedAuthority> authorities,
                @JsonProperty(value = "id", defaultValue = "0") Integer id,
                @JsonProperty(value = "status", defaultValue = "1") Integer status,
                @JsonProperty(value = "roleCode", defaultValue = "") Integer roleCode,
                @JsonProperty(value = "roles", defaultValue = "[]") List<Integer> roles,
                @JsonProperty(value = "api_pattern", defaultValue = "") Set<String> apiPattern,
                @JsonProperty(value = "functionIdList", defaultValue = "[]") List<Integer> functionIdList) {

        super(username, password,
                true, true, true, true, // 账户状态
                authorities);

        this.id = id;
        this.status = status;
        this.roleCode = roleCode != null ? roleCode : null; // 空值处理
        this.roles = roles;

        this.apiPattern = apiPattern != null && !apiPattern.isEmpty() ? apiPattern : Collections.emptySet();
        // 空值处理
        this.functionIdList = functionIdList;
    }


    /*public List<Integer> getRoles() {
        return roles;
    }

    public void setRoles(List<Integer> roles) {
        this.roles = roles;
    }


    public Integer getRoleCode() {
        return roleCode;
    }

    public void setRoleCode(Integer roleCode) {
        this.roleCode = roleCode;
    }

    public Set<String> getApiPattern() {
        return apiPattern;
    }

    public void setApiPattern(Set<String> apiPattern) {
        this.apiPattern = apiPattern;
    }
    public void setFunctionIdList(List<Integer> functionIdList) {
        this.functionIdList = functionIdList;
    }

    public List<Integer> getFunctionIdList() {
        return functionIdList;
    }*/
}
