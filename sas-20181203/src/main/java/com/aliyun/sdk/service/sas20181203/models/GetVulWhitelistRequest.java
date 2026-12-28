// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GetVulWhitelistRequest} extends {@link RequestModel}
 *
 * <p>GetVulWhitelistRequest</p>
 */
public class GetVulWhitelistRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VulWhitelistId")
    private Long vulWhitelistId;

    private GetVulWhitelistRequest(Builder builder) {
        super(builder);
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.vulWhitelistId = builder.vulWhitelistId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetVulWhitelistRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return vulWhitelistId
     */
    public Long getVulWhitelistId() {
        return this.vulWhitelistId;
    }

    public static final class Builder extends Request.Builder<GetVulWhitelistRequest, Builder> {
        private Long resourceDirectoryAccountId; 
        private Long vulWhitelistId; 

        private Builder() {
            super();
        } 

        private Builder(GetVulWhitelistRequest request) {
            super(request);
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.vulWhitelistId = request.vulWhitelistId;
        } 

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The ID of the vulnerability whitelist.</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeVulWhitelist~~">DescribeVulWhitelist</a> operation to obtain this parameter. If DescribeVulWhitelist returns an empty list, call <a href="~~ModifyCreateVulWhitelist~~">ModifyCreateVulWhitelist</a> to create a whitelist entry first, and then obtain its ID. The ID must belong to an existing whitelist record under the current account. Otherwise, the VulWhitelistNotExist error is returned.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1275</p>
         */
        public Builder vulWhitelistId(Long vulWhitelistId) {
            this.putQueryParameter("VulWhitelistId", vulWhitelistId);
            this.vulWhitelistId = vulWhitelistId;
            return this;
        }

        @Override
        public GetVulWhitelistRequest build() {
            return new GetVulWhitelistRequest(this);
        } 

    } 

}
