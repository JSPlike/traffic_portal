package com.portal.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 포털 메뉴 항목 (공통)
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PortalMenu {

    private String id;
    private String label;
    private String url;
    private boolean active;

    public static PortalMenu of(String id, String label, String url, boolean active) {
        return PortalMenu.builder()
                .id(id)
                .label(label)
                .url(url)
                .active(active)
                .build();
    }
}
