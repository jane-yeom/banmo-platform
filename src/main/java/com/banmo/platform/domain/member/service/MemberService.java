package com.banmo.platform.domain.member.service;

import com.banmo.platform.domain.member.mapper.MemberMapper;
import com.banmo.platform.domain.member.model.Member;
import com.banmo.platform.domain.member.model.SignupRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberMapper memberMapper;
    private final BCryptPasswordEncoder passwordEncoder;

    @Transactional
    public void register(SignupRequestDto dto) {
        Member member = new Member();
        member.setEmail(dto.getEmail());
        // 비밀번호 암호화 필수!
        member.setPassword(passwordEncoder.encode(dto.getPassword()));
        member.setNickname(dto.getNickname());

        member.setRole("ROLE_USER");    // 당근마켓식 권한 통일
        member.setTrustScore(0);        // 0점(무음)에서 시작하는 선율
        member.setArtist(false);        // 초기값은 일반 유저

        memberMapper.insertMember(member);
    }

    public Member findByEmail(String email) {
        return memberMapper.findByEmail(email);
    }
}