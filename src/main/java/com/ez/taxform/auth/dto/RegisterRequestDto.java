package com.ez.taxform.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequestDto {
    @Size(min = 4, max = 50)
    private String userName;

    @NotBlank
    @Size(min = 14, max = 120) // ตาม policy ของหน้าเว็บ
    private String password;

    @NotBlank
    @Size(min = 2, max = 120)
    private String fullName;

    @NotBlank
    @Email
    @Size(max = 120)
    private String email;

    // ช่องอื่นจากฟอร์ม (จะยังไม่บังคับใช้ใน step 1)
    private String logoImg;
    private String tenantNameTh;
    private String tenantNameEn;
    private String tenantTaxId;
    private String branchCode;
    private String branchNameTh;
    private String branchNameEn;
    private String tenantTel;
    private String buildingNo;
    private String addressDetailTh;
    private String province;
    private String district;
    private String subdistrict;
    private String zipCode;
    private String addressDetailEn;
}
