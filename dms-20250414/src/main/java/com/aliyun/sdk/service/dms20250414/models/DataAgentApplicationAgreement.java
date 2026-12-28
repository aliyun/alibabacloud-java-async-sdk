// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms20250414.models;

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
 * {@link DataAgentApplicationAgreement} extends {@link TeaModel}
 *
 * <p>DataAgentApplicationAgreement</p>
 */
public class DataAgentApplicationAgreement extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ExpiresAt")
    private String expiresAt;

    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("SignedAt")
    private String signedAt;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    private String workspaceId;

    private DataAgentApplicationAgreement(Builder builder) {
        this.expiresAt = builder.expiresAt;
        this.regionId = builder.regionId;
        this.signedAt = builder.signedAt;
        this.status = builder.status;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DataAgentApplicationAgreement create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return expiresAt
     */
    public String getExpiresAt() {
        return this.expiresAt;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return signedAt
     */
    public String getSignedAt() {
        return this.signedAt;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder {
        private String expiresAt; 
        private String regionId; 
        private String signedAt; 
        private String status; 
        private String workspaceId; 

        private Builder() {
        } 

        private Builder(DataAgentApplicationAgreement model) {
            this.expiresAt = model.expiresAt;
            this.regionId = model.regionId;
            this.signedAt = model.signedAt;
            this.status = model.status;
            this.workspaceId = model.workspaceId;
        } 

        /**
         * ExpiresAt.
         */
        public Builder expiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * SignedAt.
         */
        public Builder signedAt(String signedAt) {
            this.signedAt = signedAt;
            return this;
        }

        /**
         * Status.
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * WorkspaceId.
         */
        public Builder workspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }

        public DataAgentApplicationAgreement build() {
            return new DataAgentApplicationAgreement(this);
        } 

    } 

}
