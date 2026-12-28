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
 * {@link UpdateWhiteListRequest} extends {@link RequestModel}
 *
 * <p>UpdateWhiteListRequest</p>
 */
public class UpdateWhiteListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegistryId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long registryId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WhiteList")
    @com.aliyun.core.annotation.Validation(required = true)
    private String whiteList;

    private UpdateWhiteListRequest(Builder builder) {
        super(builder);
        this.registryId = builder.registryId;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.whiteList = builder.whiteList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateWhiteListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return registryId
     */
    public Long getRegistryId() {
        return this.registryId;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return whiteList
     */
    public String getWhiteList() {
        return this.whiteList;
    }

    public static final class Builder extends Request.Builder<UpdateWhiteListRequest, Builder> {
        private Long registryId; 
        private Long resourceDirectoryAccountId; 
        private String whiteList; 

        private Builder() {
            super();
        } 

        private Builder(UpdateWhiteListRequest request) {
            super(request);
            this.registryId = request.registryId;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.whiteList = request.whiteList;
        } 

        /**
         * <p>The ID of the image repository.
         * You can call the <a href="~~PageImageRegistry~~">PageImageRegistry</a> operation to obtain this parameter.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>19882</p>
         */
        public Builder registryId(Long registryId) {
            this.putQueryParameter("RegistryId", registryId);
            this.registryId = registryId;
            return this;
        }

        /**
         * <p>The ID of the member account in the resource directory. The member account is an Alibaba Cloud account.
         * You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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
         * <p>The whitelist. If multiple IP addresses are added to the whitelist, separate them with semicolons (;). You can add up to 20 IP addresses. Each address can be a single IPv4 address or a CIDR block. Only the /8, /16, and /24 subnet masks are supported. If you use commas (,) as separators, the verification fails and the IllegalParameter error (HTTP 400, error code -101) is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.XXX.XXX;192.180.XXX.XXX</p>
         */
        public Builder whiteList(String whiteList) {
            this.putQueryParameter("WhiteList", whiteList);
            this.whiteList = whiteList;
            return this;
        }

        @Override
        public UpdateWhiteListRequest build() {
            return new UpdateWhiteListRequest(this);
        } 

    } 

}
