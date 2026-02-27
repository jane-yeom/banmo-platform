package com.banmo.platform.domain.member.model; // 패키지 경로를 프로젝트 구조에 맞게 확인하세요!

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class SignupRequestDto {

    private String email;
    private String password;
    private String nickname;

    // 기본값은 USER(일반/의뢰인)로 설정하되,
    // 반주자로 가입 시 ARTIST 값을 전달받습니다.
    private String role;

    // 가입 시 약관 동의 여부 등이 추가될 수 있습니다.
    // private boolean agreement;
}