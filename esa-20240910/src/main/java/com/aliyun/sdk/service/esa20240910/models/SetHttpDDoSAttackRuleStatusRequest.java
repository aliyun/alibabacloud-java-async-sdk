// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link SetHttpDDoSAttackRuleStatusRequest} extends {@link RequestModel}
 *
 * <p>SetHttpDDoSAttackRuleStatusRequest</p>
 */
public class SetHttpDDoSAttackRuleStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleIds")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String ruleIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SiteId")
    @com.aliyun.core.annotation.Validation(required = true, minimum = 1)
    private Long siteId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    @com.aliyun.core.annotation.Validation(required = true)
    private String status;

    private SetHttpDDoSAttackRuleStatusRequest(Builder builder) {
        super(builder);
        this.ruleIds = builder.ruleIds;
        this.siteId = builder.siteId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetHttpDDoSAttackRuleStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ruleIds
     */
    public String getRuleIds() {
        return this.ruleIds;
    }

    /**
     * @return siteId
     */
    public Long getSiteId() {
        return this.siteId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<SetHttpDDoSAttackRuleStatusRequest, Builder> {
        private String ruleIds; 
        private Long siteId; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(SetHttpDDoSAttackRuleStatusRequest request) {
            super(request);
            this.ruleIds = request.ruleIds;
            this.siteId = request.siteId;
            this.status = request.status;
        } 

        /**
         * <p>The IDs of the rules to be managed. Separate multiple IDs with commas (,).</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeHttpDDoSAttackRules~~">DescribeHttpDDoSAttackRules</a> operation to obtain the rule IDs.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>87570</p>
         */
        public Builder ruleIds(String ruleIds) {
            this.putQueryParameter("RuleIds", ruleIds);
            this.ruleIds = ruleIds;
            return this;
        }

        /**
         * <p>The ID of the site. You can obtain the ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
         * <blockquote>
         * <p>The site must use the Enterprise Edition plan and pass the DDoS version check. Otherwise, the API returns the 403 SiteIdDDoSVersionCheckFailed error (DDoS version check failed for the site) or the 400 ErrSiteIdNoteEnterprise error (the site does not use the Enterprise Edition plan and cannot use this feature. Upgrade the site to the Enterprise Edition plan).</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123456****</p>
         */
        public Builder siteId(Long siteId) {
            this.putQueryParameter("SiteId", siteId);
            this.siteId = siteId;
            return this;
        }

        /**
         * <p>The status of the rule. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: Enabled.</li>
         * <li><strong>off</strong>: Disabled.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public SetHttpDDoSAttackRuleStatusRequest build() {
            return new SetHttpDDoSAttackRuleStatusRequest(this);
        } 

    } 

}
