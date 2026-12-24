// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link SetLoginConfigRequest} extends {@link RequestModel}
 *
 * <p>SetLoginConfigRequest</p>
 */
public class SetLoginConfigRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("HideOrgIdPage")
    private Boolean hideOrgIdPage;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MainBizType")
    private String mainBizType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OfficeSiteId")
    private String officeSiteId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TerminalGroupId")
    private String terminalGroupId;

    private SetLoginConfigRequest(Builder builder) {
        super(builder);
        this.hideOrgIdPage = builder.hideOrgIdPage;
        this.mainBizType = builder.mainBizType;
        this.officeSiteId = builder.officeSiteId;
        this.terminalGroupId = builder.terminalGroupId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetLoginConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return hideOrgIdPage
     */
    public Boolean getHideOrgIdPage() {
        return this.hideOrgIdPage;
    }

    /**
     * @return mainBizType
     */
    public String getMainBizType() {
        return this.mainBizType;
    }

    /**
     * @return officeSiteId
     */
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    /**
     * @return terminalGroupId
     */
    public String getTerminalGroupId() {
        return this.terminalGroupId;
    }

    public static final class Builder extends Request.Builder<SetLoginConfigRequest, Builder> {
        private Boolean hideOrgIdPage; 
        private String mainBizType; 
        private String officeSiteId; 
        private String terminalGroupId; 

        private Builder() {
            super();
        } 

        private Builder(SetLoginConfigRequest request) {
            super(request);
            this.hideOrgIdPage = request.hideOrgIdPage;
            this.mainBizType = request.mainBizType;
            this.officeSiteId = request.officeSiteId;
            this.terminalGroupId = request.terminalGroupId;
        } 

        /**
         * <p>控制纳管软终端在登录流程中是否隐藏组织 ID 页面。取值：true（隐藏）、false（不隐藏，默认）。不传时保留分组原有配置。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder hideOrgIdPage(Boolean hideOrgIdPage) {
            this.putBodyParameter("HideOrgIdPage", hideOrgIdPage);
            this.hideOrgIdPage = hideOrgIdPage;
            return this;
        }

        /**
         * <p>The main business type.</p>
         * 
         * <strong>example:</strong>
         * <p>enterprise</p>
         */
        public Builder mainBizType(String mainBizType) {
            this.putBodyParameter("MainBizType", mainBizType);
            this.mainBizType = mainBizType;
            return this;
        }

        /**
         * <p>The ID of the office network used to configure passwordless logon.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou+dir-363353****</p>
         */
        public Builder officeSiteId(String officeSiteId) {
            this.putBodyParameter("OfficeSiteId", officeSiteId);
            this.officeSiteId = officeSiteId;
            return this;
        }

        /**
         * <p>The ID of the terminal group for which to configure passwordless logon.</p>
         * 
         * <strong>example:</strong>
         * <p>tg-example</p>
         */
        public Builder terminalGroupId(String terminalGroupId) {
            this.putBodyParameter("TerminalGroupId", terminalGroupId);
            this.terminalGroupId = terminalGroupId;
            return this;
        }

        @Override
        public SetLoginConfigRequest build() {
            return new SetLoginConfigRequest(this);
        } 

    } 

}
