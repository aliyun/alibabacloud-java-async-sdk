// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link UninstallBackupClientsRequest} extends {@link RequestModel}
 *
 * <p>UninstallBackupClientsRequest</p>
 */
public class UninstallBackupClientsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientIds")
    @Deprecated
    private java.util.Map<String, ?> clientIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrossAccountRoleName")
    private String crossAccountRoleName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrossAccountType")
    private String crossAccountType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrossAccountUserId")
    private Long crossAccountUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceIds")
    @Deprecated
    private java.util.Map<String, ?> instanceIds;

    private UninstallBackupClientsRequest(Builder builder) {
        super(builder);
        this.clientIds = builder.clientIds;
        this.crossAccountRoleName = builder.crossAccountRoleName;
        this.crossAccountType = builder.crossAccountType;
        this.crossAccountUserId = builder.crossAccountUserId;
        this.instanceIds = builder.instanceIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UninstallBackupClientsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientIds
     */
    public java.util.Map<String, ?> getClientIds() {
        return this.clientIds;
    }

    /**
     * @return crossAccountRoleName
     */
    public String getCrossAccountRoleName() {
        return this.crossAccountRoleName;
    }

    /**
     * @return crossAccountType
     */
    public String getCrossAccountType() {
        return this.crossAccountType;
    }

    /**
     * @return crossAccountUserId
     */
    public Long getCrossAccountUserId() {
        return this.crossAccountUserId;
    }

    /**
     * @return instanceIds
     */
    public java.util.Map<String, ?> getInstanceIds() {
        return this.instanceIds;
    }

    public static final class Builder extends Request.Builder<UninstallBackupClientsRequest, Builder> {
        private java.util.Map<String, ?> clientIds; 
        private String crossAccountRoleName; 
        private String crossAccountType; 
        private Long crossAccountUserId; 
        private java.util.Map<String, ?> instanceIds; 

        private Builder() {
            super();
        } 

        private Builder(UninstallBackupClientsRequest request) {
            super(request);
            this.clientIds = request.clientIds;
            this.crossAccountRoleName = request.crossAccountRoleName;
            this.crossAccountType = request.crossAccountType;
            this.crossAccountUserId = request.crossAccountUserId;
            this.instanceIds = request.instanceIds;
        } 

        /**
         * <p>The list of backup client IDs. The total number of client IDs and ECS instance IDs cannot exceed 20. Otherwise, an error is reported. The actual data type of this parameter is a list of strings. Pass the value in JSON array format, such as [&quot;c-xxx1&quot;,&quot;c-xxx2&quot;]. If you pass the value in object format, a BadRequest error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;c-*********************&quot;]</p>
         */
        public Builder clientIds(java.util.Map<String, ?> clientIds) {
            String clientIdsShrink = shrink(clientIds, "ClientIds", "json");
            this.putQueryParameter("ClientIds", clientIdsShrink);
            this.clientIds = clientIds;
            return this;
        }

        /**
         * <p>The name of the RAM role created in the source account for cross-account backup.</p>
         * 
         * <strong>example:</strong>
         * <p>BackupRole</p>
         */
        public Builder crossAccountRoleName(String crossAccountRoleName) {
            this.putQueryParameter("CrossAccountRoleName", crossAccountRoleName);
            this.crossAccountRoleName = crossAccountRoleName;
            return this;
        }

        /**
         * <p>The cross-account backup type. Valid values: </p>
         * <ul>
         * <li>SELF_ACCOUNT: current account backup</li>
         * <li>CROSS_ACCOUNT: cross-account backup</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CROSS_ACCOUNT</p>
         */
        public Builder crossAccountType(String crossAccountType) {
            this.putQueryParameter("CrossAccountType", crossAccountType);
            this.crossAccountType = crossAccountType;
            return this;
        }

        /**
         * <p>The ID of the source account used for cross-account backup.</p>
         * 
         * <strong>example:</strong>
         * <p>129349237xxxxx</p>
         */
        public Builder crossAccountUserId(Long crossAccountUserId) {
            this.putQueryParameter("CrossAccountUserId", crossAccountUserId);
            this.crossAccountUserId = crossAccountUserId;
            return this;
        }

        /**
         * <p>The list of ECS instance IDs. The total number of ECS instance IDs and backup client IDs cannot exceed 20. Otherwise, an error is reported. The actual data type of this parameter is a list of strings. Pass the value in JSON array format, such as [&quot;i-xxx1&quot;,&quot;i-xxx2&quot;]. If you pass the value in object format, a BadRequest error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;i-0xi5wj5*****v3j3bh2gj5&quot;]</p>
         */
        public Builder instanceIds(java.util.Map<String, ?> instanceIds) {
            String instanceIdsShrink = shrink(instanceIds, "InstanceIds", "json");
            this.putQueryParameter("InstanceIds", instanceIdsShrink);
            this.instanceIds = instanceIds;
            return this;
        }

        @Override
        public UninstallBackupClientsRequest build() {
            return new UninstallBackupClientsRequest(this);
        } 

    } 

}
