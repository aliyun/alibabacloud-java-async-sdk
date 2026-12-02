// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link UpdateProtectionGroupRequest} extends {@link RequestModel}
 *
 * <p>UpdateProtectionGroupRequest</p>
 */
public class UpdateProtectionGroupRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DrStorageSetId")
    private String drStorageSetId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String groupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProductStorageSetId")
    private String productStorageSetId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ReplicaBandwidth")
    private Long replicaBandwidth;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Rpo")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long rpo;

    private UpdateProtectionGroupRequest(Builder builder) {
        super(builder);
        this.drStorageSetId = builder.drStorageSetId;
        this.groupId = builder.groupId;
        this.name = builder.name;
        this.productStorageSetId = builder.productStorageSetId;
        this.replicaBandwidth = builder.replicaBandwidth;
        this.rpo = builder.rpo;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateProtectionGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return drStorageSetId
     */
    public String getDrStorageSetId() {
        return this.drStorageSetId;
    }

    /**
     * @return groupId
     */
    public String getGroupId() {
        return this.groupId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return productStorageSetId
     */
    public String getProductStorageSetId() {
        return this.productStorageSetId;
    }

    /**
     * @return replicaBandwidth
     */
    public Long getReplicaBandwidth() {
        return this.replicaBandwidth;
    }

    /**
     * @return rpo
     */
    public Long getRpo() {
        return this.rpo;
    }

    public static final class Builder extends Request.Builder<UpdateProtectionGroupRequest, Builder> {
        private String drStorageSetId; 
        private String groupId; 
        private String name; 
        private String productStorageSetId; 
        private Long replicaBandwidth; 
        private Long rpo; 

        private Builder() {
            super();
        } 

        private Builder(UpdateProtectionGroupRequest request) {
            super(request);
            this.drStorageSetId = request.drStorageSetId;
            this.groupId = request.groupId;
            this.name = request.name;
            this.productStorageSetId = request.productStorageSetId;
            this.replicaBandwidth = request.replicaBandwidth;
            this.rpo = request.rpo;
        } 

        /**
         * <p>The ID of the storage set at the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>ss-000000000002</p>
         */
        public Builder drStorageSetId(String drStorageSetId) {
            this.putBodyParameter("DrStorageSetId", drStorageSetId);
            this.drStorageSetId = drStorageSetId;
            return this;
        }

        /**
         * <p>The ID of the protection group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-0006k0i2oc2uokiikou2</p>
         */
        public Builder groupId(String groupId) {
            this.putBodyParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>The name of the protection group. The name must be 2 to 128 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PG-hkg-example</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the storage set at the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>ss-000000000001</p>
         */
        public Builder productStorageSetId(String productStorageSetId) {
            this.putBodyParameter("ProductStorageSetId", productStorageSetId);
            this.productStorageSetId = productStorageSetId;
            return this;
        }

        /**
         * <p>The maximum replication bandwidth, in Mbit/s. Valid values: 80 to 640. The value must be a multiple of 8. Default value: 640.</p>
         * 
         * <strong>example:</strong>
         * <p>640</p>
         */
        public Builder replicaBandwidth(Long replicaBandwidth) {
            this.putBodyParameter("ReplicaBandwidth", replicaBandwidth);
            this.replicaBandwidth = replicaBandwidth;
            return this;
        }

        /**
         * <p>The expected recovery point objective (RPO) of the protection group, in seconds. Valid values: 120 to 604800. Default value: 900 for the production site.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>900</p>
         */
        public Builder rpo(Long rpo) {
            this.putBodyParameter("Rpo", rpo);
            this.rpo = rpo;
            return this;
        }

        @Override
        public UpdateProtectionGroupRequest build() {
            return new UpdateProtectionGroupRequest(this);
        } 

    } 

}
