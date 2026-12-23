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
 * {@link CheckSecurityEventIdRequest} extends {@link RequestModel}
 *
 * <p>CheckSecurityEventIdRequest</p>
 */
public class CheckSecurityEventIdRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityEventIds")
    private java.util.List<String> securityEventIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private String uuid;

    private CheckSecurityEventIdRequest(Builder builder) {
        super(builder);
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.securityEventIds = builder.securityEventIds;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckSecurityEventIdRequest create() {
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
     * @return securityEventIds
     */
    public java.util.List<String> getSecurityEventIds() {
        return this.securityEventIds;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<CheckSecurityEventIdRequest, Builder> {
        private Long resourceDirectoryAccountId; 
        private java.util.List<String> securityEventIds; 
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(CheckSecurityEventIdRequest request) {
            super(request);
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.securityEventIds = request.securityEventIds;
            this.uuid = request.uuid;
        } 

        /**
         * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
         * <blockquote>
         * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to query this parameter.</p>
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
         * <p>The IDs of the alert events to verify. You can specify up to 100 alert event IDs. If this parameter is left empty, the verification result <strong>Data</strong> defaults to <strong>false</strong>, which indicates that the events do not belong to the server.</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeSuspEvents~~">DescribeSuspEvents</a> operation to query this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[&quot;1234567&quot;,&quot;98765432&quot;]</p>
         */
        public Builder securityEventIds(java.util.List<String> securityEventIds) {
            this.putQueryParameter("SecurityEventIds", securityEventIds);
            this.securityEventIds = securityEventIds;
            return this;
        }

        /**
         * <p>The UUID of the server to verify.</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to query this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>96ad2473-bc60-45ba-ad1c-932e2866****</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("Uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public CheckSecurityEventIdRequest build() {
            return new CheckSecurityEventIdRequest(this);
        } 

    } 

}
