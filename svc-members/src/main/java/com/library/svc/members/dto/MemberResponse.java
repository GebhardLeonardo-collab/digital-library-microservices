package com.library.svc.members.dto;

import com.library.svc.members.model.Member;

public record MemberResponse(Member member, String source) {
}