// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link NodeAttributes} extends {@link TeaModel}
 *
 * <p>NodeAttributes</p>
 */
public class NodeAttributes extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DataDiskEncrypted")
    private Boolean dataDiskEncrypted;

    @com.aliyun.core.annotation.NameInMap("DataDiskKMSKeyId")
    private String dataDiskKMSKeyId;

    @com.aliyun.core.annotation.NameInMap("KeyPairName")
    private String keyPairName;

    @com.aliyun.core.annotation.NameInMap("MasterRootPassword")
    private String masterRootPassword;

    @com.aliyun.core.annotation.NameInMap("RamRole")
    private String ramRole;

    @com.aliyun.core.annotation.NameInMap("SecurityGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String securityGroupId;

    @com.aliyun.core.annotation.NameInMap("SystemDiskEncrypted")
    private Boolean systemDiskEncrypted;

    @com.aliyun.core.annotation.NameInMap("SystemDiskKMSKeyId")
    private String systemDiskKMSKeyId;

    @com.aliyun.core.annotation.NameInMap("VpcId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String vpcId;

    @com.aliyun.core.annotation.NameInMap("ZoneId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String zoneId;

    private NodeAttributes(Builder builder) {
        this.dataDiskEncrypted = builder.dataDiskEncrypted;
        this.dataDiskKMSKeyId = builder.dataDiskKMSKeyId;
        this.keyPairName = builder.keyPairName;
        this.masterRootPassword = builder.masterRootPassword;
        this.ramRole = builder.ramRole;
        this.securityGroupId = builder.securityGroupId;
        this.systemDiskEncrypted = builder.systemDiskEncrypted;
        this.systemDiskKMSKeyId = builder.systemDiskKMSKeyId;
        this.vpcId = builder.vpcId;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static NodeAttributes create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataDiskEncrypted
     */
    public Boolean getDataDiskEncrypted() {
        return this.dataDiskEncrypted;
    }

    /**
     * @return dataDiskKMSKeyId
     */
    public String getDataDiskKMSKeyId() {
        return this.dataDiskKMSKeyId;
    }

    /**
     * @return keyPairName
     */
    public String getKeyPairName() {
        return this.keyPairName;
    }

    /**
     * @return masterRootPassword
     */
    public String getMasterRootPassword() {
        return this.masterRootPassword;
    }

    /**
     * @return ramRole
     */
    public String getRamRole() {
        return this.ramRole;
    }

    /**
     * @return securityGroupId
     */
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    /**
     * @return systemDiskEncrypted
     */
    public Boolean getSystemDiskEncrypted() {
        return this.systemDiskEncrypted;
    }

    /**
     * @return systemDiskKMSKeyId
     */
    public String getSystemDiskKMSKeyId() {
        return this.systemDiskKMSKeyId;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder {
        private Boolean dataDiskEncrypted; 
        private String dataDiskKMSKeyId; 
        private String keyPairName; 
        private String masterRootPassword; 
        private String ramRole; 
        private String securityGroupId; 
        private Boolean systemDiskEncrypted; 
        private String systemDiskKMSKeyId; 
        private String vpcId; 
        private String zoneId; 

        private Builder() {
        } 

        private Builder(NodeAttributes model) {
            this.dataDiskEncrypted = model.dataDiskEncrypted;
            this.dataDiskKMSKeyId = model.dataDiskKMSKeyId;
            this.keyPairName = model.keyPairName;
            this.masterRootPassword = model.masterRootPassword;
            this.ramRole = model.ramRole;
            this.securityGroupId = model.securityGroupId;
            this.systemDiskEncrypted = model.systemDiskEncrypted;
            this.systemDiskKMSKeyId = model.systemDiskKMSKeyId;
            this.vpcId = model.vpcId;
            this.zoneId = model.zoneId;
        } 

        /**
         * <p>Specifies whether to enable encryption for the data cloud disk. For more information, see &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/ecs/user-guide/encrypt-a-data-disk">Encrypt encrypted data cloud disk</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/ecs/user-guide/encryption-overview">Encrypt encrypted data cloud disk</a>. Valid values:</p>
         * <ul>
         * <li>true: Enables encryption.</li>
         * <li>false: Disables encryption. This is the default value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dataDiskEncrypted(Boolean dataDiskEncrypted) {
            this.dataDiskEncrypted = dataDiskEncrypted;
            return this;
        }

        /**
         * <p>The KMS key ID for the data cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>0e478b7a-4262-4802-b8cb-00d3fb40****</p>
         */
        public Builder dataDiskKMSKeyId(String dataDiskKMSKeyId) {
            this.dataDiskKMSKeyId = dataDiskKMSKeyId;
            return this;
        }

        /**
         * <p>The ECS SSH logon key.</p>
         * 
         * <strong>example:</strong>
         * <p>emr_login</p>
         */
        public Builder keyPairName(String keyPairName) {
            this.keyPairName = keyPairName;
            return this;
        }

        /**
         * <p>The root password of the master node. This parameter is returned as empty in API responses.</p>
         * 
         * <strong>example:</strong>
         * <p>EAQ#86****</p>
         */
        public Builder masterRootPassword(String masterRootPassword) {
            this.masterRootPassword = masterRootPassword;
            return this;
        }

        /**
         * <p>The RAM role bound for ECS resource access. Default value: AliyunECSInstanceForEMRRole.</p>
         * 
         * <strong>example:</strong>
         * <p>AliyunECSInstanceForEMRRole</p>
         */
        public Builder ramRole(String ramRole) {
            this.ramRole = ramRole;
            return this;
        }

        /**
         * <p>The security group ID. EMR supports only common security groups and does not support advanced security groups.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-hp3abbae8lb6lmb1****</p>
         */
        public Builder securityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }

        /**
         * <p>Specifies whether to enable encryption for the system cloud disk. Valid values:</p>
         * <ul>
         * <li>true: Enables encryption.</li>
         * <li>false: Disables encryption. This is the default value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder systemDiskEncrypted(Boolean systemDiskEncrypted) {
            this.systemDiskEncrypted = systemDiskEncrypted;
            return this;
        }

        /**
         * <p>The KMS key ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0e478b7a-4262-4802-b8cb-00d3fb40****</p>
         */
        public Builder systemDiskKMSKeyId(String systemDiskKMSKeyId) {
            this.systemDiskKMSKeyId = systemDiskKMSKeyId;
            return this;
        }

        /**
         * <p>The VPC ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1tgey2p0ytxmdo5****</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>The zone ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing-h</p>
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }

        public NodeAttributes build() {
            return new NodeAttributes(this);
        } 

    } 

}
