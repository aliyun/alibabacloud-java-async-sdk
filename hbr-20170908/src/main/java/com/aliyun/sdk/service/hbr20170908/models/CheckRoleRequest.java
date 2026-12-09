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
 * {@link CheckRoleRequest} extends {@link RequestModel}
 *
 * <p>CheckRoleRequest</p>
 */
public class CheckRoleRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CheckRoleType")
    private String checkRoleType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrossAccountRoleName")
    private String crossAccountRoleName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrossAccountUserId")
    private Long crossAccountUserId;

    private CheckRoleRequest(Builder builder) {
        super(builder);
        this.checkRoleType = builder.checkRoleType;
        this.crossAccountRoleName = builder.crossAccountRoleName;
        this.crossAccountUserId = builder.crossAccountUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckRoleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return checkRoleType
     */
    public String getCheckRoleType() {
        return this.checkRoleType;
    }

    /**
     * @return crossAccountRoleName
     */
    public String getCrossAccountRoleName() {
        return this.crossAccountRoleName;
    }

    /**
     * @return crossAccountUserId
     */
    public Long getCrossAccountUserId() {
        return this.crossAccountUserId;
    }

    public static final class Builder extends Request.Builder<CheckRoleRequest, Builder> {
        private String checkRoleType; 
        private String crossAccountRoleName; 
        private Long crossAccountUserId; 

        private Builder() {
            super();
        } 

        private Builder(CheckRoleRequest request) {
            super(request);
            this.checkRoleType = request.checkRoleType;
            this.crossAccountRoleName = request.crossAccountRoleName;
            this.crossAccountUserId = request.crossAccountUserId;
        } 

        /**
         * <p>The role type. Valid values:</p>
         * <ul>
         * <li>EcsRole: ECS resource access permissions.</li>
         * <li>CsgRole: Cloud Storage Gateway backup permissions.</li>
         * <li>NasRole: NAS backup permissions.</li>
         * <li>OssRole: OSS backup permissions.</li>
         * <li>UdmRole: ECS instance backup permissions.</li>
         * <li>VMwareLocalRole: on-premises VMware virtual machine backup permissions.</li>
         * <li>VMwareCloudRole: cloud VMware virtual machine backup permissions.</li>
         * <li>EcsBackupRole: ECS backup permissions.</li>
         * <li>OtsRole: OTS backup permissions.</li>
         * <li>CrossAccountRole: cross-account backup permissions.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OssRole</p>
         */
        public Builder checkRoleType(String checkRoleType) {
            this.putQueryParameter("CheckRoleType", checkRoleType);
            this.checkRoleType = checkRoleType;
            return this;
        }

        /**
         * <p>The name of the role created in the RAM of the source account for cross-account backups managed by the current account.</p>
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
         * <p>The ID of the source account for cross-account backups managed by the current account.</p>
         * 
         * <strong>example:</strong>
         * <p>158975xxxxx4625</p>
         */
        public Builder crossAccountUserId(Long crossAccountUserId) {
            this.putQueryParameter("CrossAccountUserId", crossAccountUserId);
            this.crossAccountUserId = crossAccountUserId;
            return this;
        }

        @Override
        public CheckRoleRequest build() {
            return new CheckRoleRequest(this);
        } 

    } 

}
