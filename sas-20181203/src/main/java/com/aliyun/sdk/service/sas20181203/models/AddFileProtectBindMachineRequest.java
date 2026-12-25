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
 * {@link AddFileProtectBindMachineRequest} extends {@link RequestModel}
 *
 * <p>AddFileProtectBindMachineRequest</p>
 */
public class AddFileProtectBindMachineRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlertUuids")
    private java.util.List<String> alertUuids;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BlockUuids")
    private java.util.List<String> blockUuids;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NoneUuids")
    private java.util.List<String> noneUuids;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private AddFileProtectBindMachineRequest(Builder builder) {
        super(builder);
        this.alertUuids = builder.alertUuids;
        this.blockUuids = builder.blockUuids;
        this.noneUuids = builder.noneUuids;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddFileProtectBindMachineRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertUuids
     */
    public java.util.List<String> getAlertUuids() {
        return this.alertUuids;
    }

    /**
     * @return blockUuids
     */
    public java.util.List<String> getBlockUuids() {
        return this.blockUuids;
    }

    /**
     * @return noneUuids
     */
    public java.util.List<String> getNoneUuids() {
        return this.noneUuids;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<AddFileProtectBindMachineRequest, Builder> {
        private java.util.List<String> alertUuids; 
        private java.util.List<String> blockUuids; 
        private java.util.List<String> noneUuids; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(AddFileProtectBindMachineRequest request) {
            super(request);
            this.alertUuids = request.alertUuids;
            this.blockUuids = request.blockUuids;
            this.noneUuids = request.noneUuids;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The list of servers for which the alert protection level is enabled.</p>
         */
        public Builder alertUuids(java.util.List<String> alertUuids) {
            this.putQueryParameter("AlertUuids", alertUuids);
            this.alertUuids = alertUuids;
            return this;
        }

        /**
         * <p>The list of servers for which tamper-proofing is enabled.</p>
         */
        public Builder blockUuids(java.util.List<String> blockUuids) {
            this.putQueryParameter("BlockUuids", blockUuids);
            this.blockUuids = blockUuids;
            return this;
        }

        /**
         * <p>The list of servers for which the file protection feature is disabled.</p>
         */
        public Builder noneUuids(java.util.List<String> noneUuids) {
            this.putQueryParameter("NoneUuids", noneUuids);
            this.noneUuids = noneUuids;
            return this;
        }

        /**
         * <p>The ID of member accounts in the resource folder. The ID is an Alibaba Cloud account ID.</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to query the value of this parameter.</p>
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

        @Override
        public AddFileProtectBindMachineRequest build() {
            return new AddFileProtectBindMachineRequest(this);
        } 

    } 

}
