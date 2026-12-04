// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link ModifyDBInstanceConfigRequest} extends {@link RequestModel}
 *
 * <p>ModifyDBInstanceConfigRequest</p>
 */
public class ModifyDBInstanceConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConfigName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String configName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConfigValue")
    @com.aliyun.core.annotation.Validation(required = true)
    private String configValue;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerAccount")
    private String ownerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SwitchTime")
    private String switchTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SwitchTimeMode")
    private String switchTimeMode;

    private ModifyDBInstanceConfigRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.configName = builder.configName;
        this.configValue = builder.configValue;
        this.DBInstanceId = builder.DBInstanceId;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.resourceGroupId = builder.resourceGroupId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.switchTime = builder.switchTime;
        this.switchTimeMode = builder.switchTimeMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyDBInstanceConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return configName
     */
    public String getConfigName() {
        return this.configName;
    }

    /**
     * @return configValue
     */
    public String getConfigValue() {
        return this.configValue;
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return ownerAccount
     */
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return switchTime
     */
    public String getSwitchTime() {
        return this.switchTime;
    }

    /**
     * @return switchTimeMode
     */
    public String getSwitchTimeMode() {
        return this.switchTimeMode;
    }

    public static final class Builder extends Request.Builder<ModifyDBInstanceConfigRequest, Builder> {
        private String clientToken; 
        private String configName; 
        private String configValue; 
        private String DBInstanceId; 
        private String ownerAccount; 
        private Long ownerId; 
        private String resourceGroupId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String switchTime; 
        private String switchTimeMode; 

        private Builder() {
            super();
        } 

        private Builder(ModifyDBInstanceConfigRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.configName = request.configName;
            this.configValue = request.configValue;
            this.DBInstanceId = request.DBInstanceId;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.resourceGroupId = request.resourceGroupId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.switchTime = request.switchTime;
            this.switchTimeMode = request.switchTimeMode;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request and prevent duplicate submissions. You can use the client to generate the token. The token must be unique across different requests and can be up to 64 ASCII characters in length. The token cannot contain non-ASCII characters.</p>
         * 
         * <strong>example:</strong>
         * <p>6000170000591aed949d0f****</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The name of the configuration item to be modified. This parameter must be used together with the ConfigValue parameter.</p>
         * <details>
         * <summary>Configuration items for ApsaraDB RDS for PostgreSQL</summary>
         * 
         * <ul>
         * <li><strong>pgbouncer</strong>: modifies the PgBouncer feature.</li>
         * <li><strong>encryptionKey</strong>: modifies the cloud disk encryption feature.</li>
         * <li><strong>duckdb_create_databases</strong>: configures databases on the primary instance as DuckDB column store databases in batches.</li>
         * <li><strong>duckdb_prepare_dependency</strong>: configures the primary instance with one click so that its parameters and minor engine version meet the <a href="https://help.aliyun.com/document_detail/2977241.html">prerequisites</a> for creating a DuckDB-based analytical instance. If read-only instances have been created for the primary instance, the read-only instances are also modified in synchronization.</li>
         * <li><strong>enable_db_visible_by_connect_rls</strong>: enables CONNECT RLS to control database visibility for the instance.</li>
         * <li><strong>set_db_visible_by_connect_rls</strong>: enables CONNECT RLS to control database visibility for a database. This parameter can be invoked only after CONNECT RLS is enabled for the instance.</li>
         * </ul>
         * </details>
         * 
         * <details>
         * <summary>Configuration items for ApsaraDB RDS for SQL Server</summary>
         * 
         * <p>&lt;props=&quot;intl&quot;&gt;</p>
         * <ul>
         * <li><strong>clear_errorlog</strong>: clears error logs.</li>
         * <li><strong>encryptionKey</strong>: modifies the cloud disk encryption feature. This feature is not supported for serverless instances and the shared instance type.</li>
         * </ul>
         * <p>&lt;props=&quot;china&quot;&gt;</p>
         * <ul>
         * <li><strong>backup_recovery_model</strong>: enables the simple recovery model. Only Basic Edition instances support this feature. <strong>This feature does not support shutdown after it is enabled</strong>.</li>
         * <li><strong>clear_errorlog</strong>: clears error logs.</li>
         * <li><strong>encryptionKey</strong>: modifies the cloud disk encryption feature. This feature is not supported for serverless instances and the shared instance type.</li>
         * </ul>
         * </details>
         * 
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pgbouncer</p>
         */
        public Builder configName(String configName) {
            this.putQueryParameter("ConfigName", configName);
            this.configName = configName;
            return this;
        }

        /**
         * <p>The value of the configuration item to be modified. This parameter must be used together with the ConfigName parameter.</p>
         * <details>
         * <summary>Values of configuration items for ApsaraDB RDS for PostgreSQL</summary>
         * 
         * <ul>
         * <li>PgBouncer feature: <strong>true</strong> (enable) and <strong>false</strong> (disable).</li>
         * <li>Cloud disk encryption feature:<ul>
         * <li><strong>ServiceKey</strong>: uses an automatically service key, which is the default service customer master key (CMK) managed by ApsaraDB RDS, to enable cloud disk encryption.</li>
         * <li><strong><Key></strong>: uses a custom key to enable cloud disk encryption or replace the current key. Example: <code>494c98ce-f2b5-48ab-96ab-36c986b6****</code>.</li>
         * <li><strong>disabled</strong>: disables cloud disk encryption.</li>
         * </ul>
         * </li>
         * <li>One-click repair of prerequisites for creating a DuckDB-based analytical instance: <strong>duckdb_prepare_dependency</strong>.</li>
         * <li>Batch configuration of databases on the primary instance as DuckDB column store databases. The value is a JSON string. Example: <code>{&quot;dbNames&quot;: &quot;db1,db2,db3&quot;, &quot;accountName&quot;: &quot;yourSuperAccountName&quot;}</code>. Parameters:<ul>
         * <li><strong>dbNames</strong>: the names of the databases to be converted to DuckDB column store databases. Separate multiple database names with commas (,).</li>
         * <li><strong>accountName</strong>: the privileged account. You need to configure only one privileged account.</li>
         * </ul>
         * </li>
         * <li>Enable CONNECT RLS to control database visibility for the instance: <strong>true</strong> (enable).</li>
         * <li>Enable CONNECT RLS to control database visibility for a database: the <strong>names of the databases</strong> controlled by CONNECT RLS. Separate multiple database names with commas (,). Example: <strong>testdb1,testdb2</strong>. When a client connects to a database for which CONNECT RLS is enabled, the database list is correctly displayed based on whether the client has the CONNECT permission on other databases.</details>
         * <details>
         * <summary>Values of configuration items for ApsaraDB RDS for SQL Server</summary></li>
         * </ul>
         * <p>&lt;props=&quot;intl&quot;&gt;</p>
         * <ul>
         * <li>Error log cleanup feature: <strong>1</strong> (confirm cleanup).</li>
         * <li>Cloud disk encryption feature (<strong>this feature cannot be disabled after it is enabled</strong>):<ul>
         * <li><strong>serviceKey</strong>: uses an automatically service key, which is the default service CMK managed by ApsaraDB RDS, to enable cloud disk encryption.</li>
         * <li><strong><Key></strong>: uses a custom key to enable cloud disk encryption or replace the current key. Example: <code>494c98ce-f2b5-48ab-96ab-36c986b6****</code>.</li>
         * </ul>
         * </li>
         * </ul>
         * <p>&lt;props=&quot;china&quot;&gt;</p>
         * <ul>
         * <li>Simple recovery model feature: <strong>simple</strong> (enable simple recovery).</li>
         * <li>Error log cleanup feature: <strong>1</strong> (confirm cleanup).</li>
         * <li>Cloud disk encryption feature (<strong>this feature cannot be disabled after it is enabled</strong>):<ul>
         * <li><strong>serviceKey</strong>: uses an automatically service key, which is the default service CMK managed by ApsaraDB RDS, to enable cloud disk encryption.</li>
         * <li><strong><Key></strong>: uses a custom key to enable cloud disk encryption or replace the current key. Example: <code>494c98ce-f2b5-48ab-96ab-36c986b6****</code>.</li>
         * </ul>
         * </li>
         * </ul>
         * </details>
         * 
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder configValue(String configValue) {
            this.putQueryParameter("ConfigValue", configValue);
            this.configValue = configValue;
            return this;
        }

        /**
         * <p>The instance ID. You can call the DescribeDBInstances operation to query the ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pgm-2ze****</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * OwnerAccount.
         */
        public Builder ownerAccount(String ownerAccount) {
            this.putQueryParameter("OwnerAccount", ownerAccount);
            this.ownerAccount = ownerAccount;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The resource group ID. You can call the DescribeDBInstanceAttribute operation to query the ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-bp67acfmxazb4p****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>The time when the modification is executed. Perform the specification change during off-peak hours. Specify the time in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format. The time must be in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-05-06T09:24:00Z</p>
         */
        public Builder switchTime(String switchTime) {
            this.putQueryParameter("SwitchTime", switchTime);
            this.switchTime = switchTime;
            return this;
        }

        /**
         * <p>The switching time. Valid values:</p>
         * <ul>
         * <li><strong>Immediate</strong>: takes effect immediately.</li>
         * <li><strong>MaintainTime</strong>: takes effect within the maintenance window. You can call the ModifyDBInstanceMaintainTime operation to modify the maintenance window.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Immediate</p>
         */
        public Builder switchTimeMode(String switchTimeMode) {
            this.putQueryParameter("SwitchTimeMode", switchTimeMode);
            this.switchTimeMode = switchTimeMode;
            return this;
        }

        @Override
        public ModifyDBInstanceConfigRequest build() {
            return new ModifyDBInstanceConfigRequest(this);
        } 

    } 

}
