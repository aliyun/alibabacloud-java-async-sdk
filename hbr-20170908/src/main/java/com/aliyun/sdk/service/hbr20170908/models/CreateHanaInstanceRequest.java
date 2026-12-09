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
 * {@link CreateHanaInstanceRequest} extends {@link RequestModel}
 *
 * <p>CreateHanaInstanceRequest</p>
 */
public class CreateHanaInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlertSetting")
    private String alertSetting;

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
    @com.aliyun.core.annotation.NameInMap("EcsInstanceId")
    private String ecsInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HanaName")
    private String hanaName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Host")
    private String host;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceNumber")
    private Integer instanceNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Password")
    private String password;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Sid")
    private String sid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UseSsl")
    private Boolean useSsl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserName")
    private String userName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ValidateCertificate")
    private Boolean validateCertificate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VaultId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String vaultId;

    private CreateHanaInstanceRequest(Builder builder) {
        super(builder);
        this.alertSetting = builder.alertSetting;
        this.crossAccountRoleName = builder.crossAccountRoleName;
        this.crossAccountType = builder.crossAccountType;
        this.crossAccountUserId = builder.crossAccountUserId;
        this.ecsInstanceId = builder.ecsInstanceId;
        this.hanaName = builder.hanaName;
        this.host = builder.host;
        this.instanceNumber = builder.instanceNumber;
        this.password = builder.password;
        this.resourceGroupId = builder.resourceGroupId;
        this.sid = builder.sid;
        this.useSsl = builder.useSsl;
        this.userName = builder.userName;
        this.validateCertificate = builder.validateCertificate;
        this.vaultId = builder.vaultId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateHanaInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertSetting
     */
    public String getAlertSetting() {
        return this.alertSetting;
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
     * @return ecsInstanceId
     */
    public String getEcsInstanceId() {
        return this.ecsInstanceId;
    }

    /**
     * @return hanaName
     */
    public String getHanaName() {
        return this.hanaName;
    }

    /**
     * @return host
     */
    public String getHost() {
        return this.host;
    }

    /**
     * @return instanceNumber
     */
    public Integer getInstanceNumber() {
        return this.instanceNumber;
    }

    /**
     * @return password
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return sid
     */
    public String getSid() {
        return this.sid;
    }

    /**
     * @return useSsl
     */
    public Boolean getUseSsl() {
        return this.useSsl;
    }

    /**
     * @return userName
     */
    public String getUserName() {
        return this.userName;
    }

    /**
     * @return validateCertificate
     */
    public Boolean getValidateCertificate() {
        return this.validateCertificate;
    }

    /**
     * @return vaultId
     */
    public String getVaultId() {
        return this.vaultId;
    }

    public static final class Builder extends Request.Builder<CreateHanaInstanceRequest, Builder> {
        private String alertSetting; 
        private String crossAccountRoleName; 
        private String crossAccountType; 
        private Long crossAccountUserId; 
        private String ecsInstanceId; 
        private String hanaName; 
        private String host; 
        private Integer instanceNumber; 
        private String password; 
        private String resourceGroupId; 
        private String sid; 
        private Boolean useSsl; 
        private String userName; 
        private Boolean validateCertificate; 
        private String vaultId; 

        private Builder() {
            super();
        } 

        private Builder(CreateHanaInstanceRequest request) {
            super(request);
            this.alertSetting = request.alertSetting;
            this.crossAccountRoleName = request.crossAccountRoleName;
            this.crossAccountType = request.crossAccountType;
            this.crossAccountUserId = request.crossAccountUserId;
            this.ecsInstanceId = request.ecsInstanceId;
            this.hanaName = request.hanaName;
            this.host = request.host;
            this.instanceNumber = request.instanceNumber;
            this.password = request.password;
            this.resourceGroupId = request.resourceGroupId;
            this.sid = request.sid;
            this.useSsl = request.useSsl;
            this.userName = request.userName;
            this.validateCertificate = request.validateCertificate;
            this.vaultId = request.vaultId;
        } 

        /**
         * <p>The alert settings. Valid values:</p>
         * <ul>
         * <li>INHERITED: Uses the same alert method as the backup vault.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>INHERITED</p>
         */
        public Builder alertSetting(String alertSetting) {
            this.putQueryParameter("AlertSetting", alertSetting);
            this.alertSetting = alertSetting;
            return this;
        }

        /**
         * <p>The name of the RAM role created in the source account for cross-account backup managed by the current account.</p>
         * 
         * <strong>example:</strong>
         * <p>hbrcrossrole</p>
         */
        public Builder crossAccountRoleName(String crossAccountRoleName) {
            this.putQueryParameter("CrossAccountRoleName", crossAccountRoleName);
            this.crossAccountRoleName = crossAccountRoleName;
            return this;
        }

        /**
         * <p>The cross-account backup type. Valid values:</p>
         * <ul>
         * <li><strong>SELF_ACCOUNT</strong>: Backs up resources within the current account.</li>
         * <li><strong>CROSS_ACCOUNT</strong>: Backs up resources across accounts.</li>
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
         * <p>The ID of the source account for cross-account backup managed by the current account.</p>
         * 
         * <strong>example:</strong>
         * <p>158975xxxxx4625</p>
         */
        public Builder crossAccountUserId(Long crossAccountUserId) {
            this.putQueryParameter("CrossAccountUserId", crossAccountUserId);
            this.crossAccountUserId = crossAccountUserId;
            return this;
        }

        /**
         * <p>The instance IDs of all nodes of the HANA system to be registered. Cloud Backup installs backup clients on these nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;i-uf6ir9y******hvisj&quot;]</p>
         */
        public Builder ecsInstanceId(String ecsInstanceId) {
            this.putQueryParameter("EcsInstanceId", ecsInstanceId);
            this.ecsInstanceId = ecsInstanceId;
            return this;
        }

        /**
         * <p>The name of the SAP HANA instance.</p>
         * 
         * <strong>example:</strong>
         * <p>HANA-DEV</p>
         */
        public Builder hanaName(String hanaName) {
            this.putQueryParameter("HanaName", hanaName);
            this.hanaName = hanaName;
            return this;
        }

        /**
         * <p>The private or internal IP address of the primary node of the SAP HANA instance.</p>
         * 
         * <strong>example:</strong>
         * <p>47.100.XX.XX</p>
         */
        public Builder host(String host) {
            this.putQueryParameter("Host", host);
            this.host = host;
            return this;
        }

        /**
         * <p>The instance number specified when SAP HANA is installed.</p>
         * 
         * <strong>example:</strong>
         * <p>00</p>
         */
        public Builder instanceNumber(Integer instanceNumber) {
            this.putQueryParameter("InstanceNumber", instanceNumber);
            this.instanceNumber = instanceNumber;
            return this;
        }

        /**
         * <p>The password used to connect to the SAP HANA instance.</p>
         * 
         * <strong>example:</strong>
         * <hr>
         */
        public Builder password(String password) {
            this.putQueryParameter("Password", password);
            this.password = password;
            return this;
        }

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm4ebtpkzx7zy</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The system ID (SID) of the SAP HANA database. For more information, see <a href="https://answers.sap.com/questions/555192/how-to-find-sid-user-and-instance-number-of-hana-d.html?spm=a2c4g.11186623.0.0.55c34b4ftZeXNK">How to find SID</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>HXE</p>
         */
        public Builder sid(String sid) {
            this.putQueryParameter("Sid", sid);
            this.sid = sid;
            return this;
        }

        /**
         * <p>Specifies whether to enable SSL connections to securely connect to the database.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder useSsl(Boolean useSsl) {
            this.putQueryParameter("UseSsl", useSsl);
            this.useSsl = useSsl;
            return this;
        }

        /**
         * <p>The username of the SYSTEMDB database.</p>
         * 
         * <strong>example:</strong>
         * <p>admin</p>
         */
        public Builder userName(String userName) {
            this.putQueryParameter("UserName", userName);
            this.userName = userName;
            return this;
        }

        /**
         * <p>Specifies whether to validate the SSL certificate of the database server.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder validateCertificate(Boolean validateCertificate) {
            this.putQueryParameter("ValidateCertificate", validateCertificate);
            this.validateCertificate = validateCertificate;
            return this;
        }

        /**
         * <p>The ID of the backup vault.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>v-0003v4a******gfv2</p>
         */
        public Builder vaultId(String vaultId) {
            this.putQueryParameter("VaultId", vaultId);
            this.vaultId = vaultId;
            return this;
        }

        @Override
        public CreateHanaInstanceRequest build() {
            return new CreateHanaInstanceRequest(this);
        } 

    } 

}
