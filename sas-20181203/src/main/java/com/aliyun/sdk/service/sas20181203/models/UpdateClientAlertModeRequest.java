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
 * {@link UpdateClientAlertModeRequest} extends {@link RequestModel}
 *
 * <p>UpdateClientAlertModeRequest</p>
 */
public class UpdateClientAlertModeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Mode")
    private String mode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuids")
    private java.util.List<String> uuids;

    private UpdateClientAlertModeRequest(Builder builder) {
        super(builder);
        this.mode = builder.mode;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.uuids = builder.uuids;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateClientAlertModeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return mode
     */
    public String getMode() {
        return this.mode;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return uuids
     */
    public java.util.List<String> getUuids() {
        return this.uuids;
    }

    public static final class Builder extends Request.Builder<UpdateClientAlertModeRequest, Builder> {
        private String mode; 
        private Long resourceDirectoryAccountId; 
        private java.util.List<String> uuids; 

        private Builder() {
            super();
        } 

        private Builder(UpdateClientAlertModeRequest request) {
            super(request);
            this.mode = request.mode;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.uuids = request.uuids;
        } 

        /**
         * <p>Specifies the protection mode. Valid values:</p>
         * <ul>
         * <li><strong>strict</strong>: Strict mode. Defense mode has a certain risk of false positives and is recommended during critical event protection.</li>
         * <li><strong>balance</strong>: Balance mode. Defense mode detects more suspicious risks while reducing false positives.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>balance</p>
         */
        public Builder mode(String mode) {
            this.putQueryParameter("Mode", mode);
            this.mode = mode;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts.</p>
         * <blockquote>
         * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1766185894104675</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The list of server UUIDs.</p>
         */
        public Builder uuids(java.util.List<String> uuids) {
            this.putQueryParameter("Uuids", uuids);
            this.uuids = uuids;
            return this;
        }

        @Override
        public UpdateClientAlertModeRequest build() {
            return new UpdateClientAlertModeRequest(this);
        } 

    } 

}
