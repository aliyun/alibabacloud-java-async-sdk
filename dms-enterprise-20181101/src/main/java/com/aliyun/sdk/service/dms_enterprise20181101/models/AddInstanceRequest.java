// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link AddInstanceRequest} extends {@link RequestModel}
 *
 * <p>AddInstanceRequest</p>
 */
public class AddInstanceRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataLinkName")
    private String dataLinkName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DatabasePassword")
    private String databasePassword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DatabaseUser")
    private String databaseUser;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DbaId")
    private Long dbaId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DdlOnline")
    private Integer ddlOnline;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EcsInstanceId")
    private String ecsInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EcsRegion")
    private String ecsRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableSellCommon")
    private String enableSellCommon;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableSellSitd")
    private String enableSellSitd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableSellStable")
    private String enableSellStable;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableSellTrust")
    @com.aliyun.core.annotation.Validation(required = true)
    private String enableSellTrust;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnvType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String envType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExportTimeout")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer exportTimeout;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Host")
    @com.aliyun.core.annotation.Validation(required = true)
    private String host;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceAlias")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceAlias;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceSource")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceSource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LoginType")
    private Integer loginType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NetworkType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String networkType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Port")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer port;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QueryTimeout")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer queryTimeout;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RoleArn")
    private String roleArn;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SafeRule")
    private String safeRule;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Sid")
    private String sid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SkipTest")
    private Boolean skipTest;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateId")
    private Long templateId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateType")
    private String templateType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tid")
    private Long tid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UseDsql")
    private Integer useDsql;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UseSsl")
    @com.aliyun.core.annotation.Validation(maximum = 1)
    private Integer useSsl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VpcId")
    private String vpcId;

    private AddInstanceRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.dataLinkName = builder.dataLinkName;
        this.databasePassword = builder.databasePassword;
        this.databaseUser = builder.databaseUser;
        this.dbaId = builder.dbaId;
        this.ddlOnline = builder.ddlOnline;
        this.ecsInstanceId = builder.ecsInstanceId;
        this.ecsRegion = builder.ecsRegion;
        this.enableSellCommon = builder.enableSellCommon;
        this.enableSellSitd = builder.enableSellSitd;
        this.enableSellStable = builder.enableSellStable;
        this.enableSellTrust = builder.enableSellTrust;
        this.envType = builder.envType;
        this.exportTimeout = builder.exportTimeout;
        this.host = builder.host;
        this.instanceAlias = builder.instanceAlias;
        this.instanceSource = builder.instanceSource;
        this.instanceType = builder.instanceType;
        this.loginType = builder.loginType;
        this.networkType = builder.networkType;
        this.port = builder.port;
        this.queryTimeout = builder.queryTimeout;
        this.roleArn = builder.roleArn;
        this.safeRule = builder.safeRule;
        this.sid = builder.sid;
        this.skipTest = builder.skipTest;
        this.templateId = builder.templateId;
        this.templateType = builder.templateType;
        this.tid = builder.tid;
        this.useDsql = builder.useDsql;
        this.useSsl = builder.useSsl;
        this.vpcId = builder.vpcId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return dataLinkName
     */
    public String getDataLinkName() {
        return this.dataLinkName;
    }

    /**
     * @return databasePassword
     */
    public String getDatabasePassword() {
        return this.databasePassword;
    }

    /**
     * @return databaseUser
     */
    public String getDatabaseUser() {
        return this.databaseUser;
    }

    /**
     * @return dbaId
     */
    public Long getDbaId() {
        return this.dbaId;
    }

    /**
     * @return ddlOnline
     */
    public Integer getDdlOnline() {
        return this.ddlOnline;
    }

    /**
     * @return ecsInstanceId
     */
    public String getEcsInstanceId() {
        return this.ecsInstanceId;
    }

    /**
     * @return ecsRegion
     */
    public String getEcsRegion() {
        return this.ecsRegion;
    }

    /**
     * @return enableSellCommon
     */
    public String getEnableSellCommon() {
        return this.enableSellCommon;
    }

    /**
     * @return enableSellSitd
     */
    public String getEnableSellSitd() {
        return this.enableSellSitd;
    }

    /**
     * @return enableSellStable
     */
    public String getEnableSellStable() {
        return this.enableSellStable;
    }

    /**
     * @return enableSellTrust
     */
    public String getEnableSellTrust() {
        return this.enableSellTrust;
    }

    /**
     * @return envType
     */
    public String getEnvType() {
        return this.envType;
    }

    /**
     * @return exportTimeout
     */
    public Integer getExportTimeout() {
        return this.exportTimeout;
    }

    /**
     * @return host
     */
    public String getHost() {
        return this.host;
    }

    /**
     * @return instanceAlias
     */
    public String getInstanceAlias() {
        return this.instanceAlias;
    }

    /**
     * @return instanceSource
     */
    public String getInstanceSource() {
        return this.instanceSource;
    }

    /**
     * @return instanceType
     */
    public String getInstanceType() {
        return this.instanceType;
    }

    /**
     * @return loginType
     */
    public Integer getLoginType() {
        return this.loginType;
    }

    /**
     * @return networkType
     */
    public String getNetworkType() {
        return this.networkType;
    }

    /**
     * @return port
     */
    public Integer getPort() {
        return this.port;
    }

    /**
     * @return queryTimeout
     */
    public Integer getQueryTimeout() {
        return this.queryTimeout;
    }

    /**
     * @return roleArn
     */
    public String getRoleArn() {
        return this.roleArn;
    }

    /**
     * @return safeRule
     */
    public String getSafeRule() {
        return this.safeRule;
    }

    /**
     * @return sid
     */
    public String getSid() {
        return this.sid;
    }

    /**
     * @return skipTest
     */
    public Boolean getSkipTest() {
        return this.skipTest;
    }

    /**
     * @return templateId
     */
    public Long getTemplateId() {
        return this.templateId;
    }

    /**
     * @return templateType
     */
    public String getTemplateType() {
        return this.templateType;
    }

    /**
     * @return tid
     */
    public Long getTid() {
        return this.tid;
    }

    /**
     * @return useDsql
     */
    public Integer getUseDsql() {
        return this.useDsql;
    }

    /**
     * @return useSsl
     */
    public Integer getUseSsl() {
        return this.useSsl;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    public static final class Builder extends Request.Builder<AddInstanceRequest, Builder> {
        private String regionId; 
        private String dataLinkName; 
        private String databasePassword; 
        private String databaseUser; 
        private Long dbaId; 
        private Integer ddlOnline; 
        private String ecsInstanceId; 
        private String ecsRegion; 
        private String enableSellCommon; 
        private String enableSellSitd; 
        private String enableSellStable; 
        private String enableSellTrust; 
        private String envType; 
        private Integer exportTimeout; 
        private String host; 
        private String instanceAlias; 
        private String instanceSource; 
        private String instanceType; 
        private Integer loginType; 
        private String networkType; 
        private Integer port; 
        private Integer queryTimeout; 
        private String roleArn; 
        private String safeRule; 
        private String sid; 
        private Boolean skipTest; 
        private Long templateId; 
        private String templateType; 
        private Long tid; 
        private Integer useDsql; 
        private Integer useSsl; 
        private String vpcId; 

        private Builder() {
            super();
        } 

        private Builder(AddInstanceRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.dataLinkName = request.dataLinkName;
            this.databasePassword = request.databasePassword;
            this.databaseUser = request.databaseUser;
            this.dbaId = request.dbaId;
            this.ddlOnline = request.ddlOnline;
            this.ecsInstanceId = request.ecsInstanceId;
            this.ecsRegion = request.ecsRegion;
            this.enableSellCommon = request.enableSellCommon;
            this.enableSellSitd = request.enableSellSitd;
            this.enableSellStable = request.enableSellStable;
            this.enableSellTrust = request.enableSellTrust;
            this.envType = request.envType;
            this.exportTimeout = request.exportTimeout;
            this.host = request.host;
            this.instanceAlias = request.instanceAlias;
            this.instanceSource = request.instanceSource;
            this.instanceType = request.instanceType;
            this.loginType = request.loginType;
            this.networkType = request.networkType;
            this.port = request.port;
            this.queryTimeout = request.queryTimeout;
            this.roleArn = request.roleArn;
            this.safeRule = request.safeRule;
            this.sid = request.sid;
            this.skipTest = request.skipTest;
            this.templateId = request.templateId;
            this.templateType = request.templateType;
            this.tid = request.tid;
            this.useDsql = request.useDsql;
            this.useSsl = request.useSsl;
            this.vpcId = request.vpcId;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The name of the cross-database query datalink.</p>
         * <blockquote>
         * <ul>
         * <li>This parameter is required if UseDsql is set to 1.</li>
         * <li>The DBLink name can contain only lowercase letters and underscores (_).</li>
         * <li>The DBLink name must be globally unique within the tenant.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>dblink_test</p>
         */
        public Builder dataLinkName(String dataLinkName) {
            this.putQueryParameter("DataLinkName", dataLinkName);
            this.dataLinkName = dataLinkName;
            return this;
        }

        /**
         * <p>The database password.</p>
         * 
         * <strong>example:</strong>
         * <p>test***</p>
         */
        public Builder databasePassword(String databasePassword) {
            this.putQueryParameter("DatabasePassword", databasePassword);
            this.databasePassword = databasePassword;
            return this;
        }

        /**
         * <p>The database account.</p>
         * 
         * <strong>example:</strong>
         * <p>testsdb</p>
         */
        public Builder databaseUser(String databaseUser) {
            this.putQueryParameter("DatabaseUser", databaseUser);
            this.databaseUser = databaseUser;
            return this;
        }

        /**
         * <p>The user ID of the DBA for the instance. You can call the <a href="https://help.aliyun.com/document_detail/141938.html">ListUsers</a> or <a href="https://help.aliyun.com/document_detail/141567.html">GetInstance</a> operation to obtain this value.</p>
         * 
         * <strong>example:</strong>
         * <p>27****</p>
         */
        public Builder dbaId(Long dbaId) {
            this.putQueryParameter("DbaId", dbaId);
            this.dbaId = dbaId;
            return this;
        }

        /**
         * <p>Specifies whether DMS structure change is prioritized. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Do not use.</li>
         * <li><strong>1</strong>: Native Online DDL takes priority.</li>
         * <li><strong>2</strong>: DMS lock-free structure change takes priority.</li>
         * </ul>
         * <blockquote>
         * <p>Supported database types: ApsaraDB RDS for MySQL, PolarDB for MySQL, MyBase for MySQL, and other MySQL sources.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder ddlOnline(Integer ddlOnline) {
            this.putQueryParameter("DdlOnline", ddlOnline);
            this.ddlOnline = ddlOnline;
            return this;
        }

        /**
         * <p>The instance ID. For example, if your instance is a Database Gateway instance, enter the gateway ID.</p>
         * <blockquote>
         * <p>This parameter is required if InstanceSource is set to ECS_OWN or GATEWAY.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>i-2zei9gs1t7h8l7ac****</p>
         */
        public Builder ecsInstanceId(String ecsInstanceId) {
            this.putQueryParameter("EcsInstanceId", ecsInstanceId);
            this.ecsInstanceId = ecsInstanceId;
            return this;
        }

        /**
         * <p>The region in which the instance resides.</p>
         * <blockquote>
         * <p>This parameter is required if InstanceSource is set to RDS, ECS_OWN, GATEWAY, or VPC_IDC.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder ecsRegion(String ecsRegion) {
            this.putQueryParameter("EcsRegion", ecsRegion);
            this.ecsRegion = ecsRegion;
            return this;
        }

        /**
         * <p>Specifies whether to enable the security collaboration feature for the instance. Valid values:</p>
         * <ul>
         * <li>Y: Enable.</li>
         * <li>N: Do not enable.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Y</p>
         */
        public Builder enableSellCommon(String enableSellCommon) {
            this.putQueryParameter("EnableSellCommon", enableSellCommon);
            this.enableSellCommon = enableSellCommon;
            return this;
        }

        /**
         * <p>Specifies whether to enable the sensitive data protection feature for the instance. Valid values:</p>
         * <ul>
         * <li>Y: Enable.</li>
         * <li>N: Do not enable.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Y</p>
         */
        public Builder enableSellSitd(String enableSellSitd) {
            this.putQueryParameter("EnableSellSitd", enableSellSitd);
            this.enableSellSitd = enableSellSitd;
            return this;
        }

        /**
         * <p>Specifies whether to enable the stable change feature for the instance. Valid values:</p>
         * <ul>
         * <li>Y: Enable.</li>
         * <li>N: Do not enable.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>N</p>
         */
        public Builder enableSellStable(String enableSellStable) {
            this.putQueryParameter("EnableSellStable", enableSellStable);
            this.enableSellStable = enableSellStable;
            return this;
        }

        /**
         * <p>Specifies whether to enable security hosting for the instance. Valid values:</p>
         * <ul>
         * <li>Y: Enable security hosting mode.</li>
         * <li>N: Do not enable security hosting mode.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Y</p>
         */
        public Builder enableSellTrust(String enableSellTrust) {
            this.putQueryParameter("EnableSellTrust", enableSellTrust);
            this.enableSellTrust = enableSellTrust;
            return this;
        }

        /**
         * <p>The environment type. Valid values:</p>
         * <ul>
         * <li><strong>product</strong>: production environment.</li>
         * <li><strong>dev</strong>: development environment.</li>
         * <li><strong>pre</strong>: pre-release environment.</li>
         * <li><strong>test</strong>: test environment.</li>
         * <li><strong>sit</strong>: SIT environment.</li>
         * <li><strong>uat</strong>: UAT environment.</li>
         * <li><strong>pet</strong>: stress testing environment.</li>
         * <li><strong>stag</strong>: STAG environment.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>product</p>
         */
        public Builder envType(String envType) {
            this.putQueryParameter("EnvType", envType);
            this.envType = envType;
            return this;
        }

        /**
         * <p>The export timeout period. Unit: seconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>86400</p>
         */
        public Builder exportTimeout(Integer exportTimeout) {
            this.putQueryParameter("ExportTimeout", exportTimeout);
            this.exportTimeout = exportTimeout;
            return this;
        }

        /**
         * <p>The database connection address.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp1g3tf90******.sqlserver.rds.aliyuncs.com</p>
         */
        public Builder host(String host) {
            this.putQueryParameter("Host", host);
            this.host = host;
            return this;
        }

        /**
         * <p>The alias of the instance, which helps you quickly identify the instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Test instance.</p>
         */
        public Builder instanceAlias(String instanceAlias) {
            this.putQueryParameter("InstanceAlias", instanceAlias);
            this.instanceAlias = instanceAlias;
            return this;
        }

        /**
         * <p>The source of the instance. Valid values:</p>
         * <ul>
         * <li><strong>PUBLIC_OWN</strong>: a self-managed instance connected over the Internet.</li>
         * <li><strong>RDS</strong>: an ApsaraDB RDS instance.</li>
         * <li><strong>ECS_OWN</strong>: a self-managed instance on an ECS instance.</li>
         * <li><strong>VPC_IDC</strong>: a self-managed instance in a VPC-connected IDC.</li>
         * <li><strong>GATEWAY</strong>: a Database Gateway instance.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        public Builder instanceSource(String instanceSource) {
            this.putQueryParameter("InstanceSource", instanceSource);
            this.instanceSource = instanceSource;
            return this;
        }

        /**
         * <p>The database type. For valid values, see <a href="https://help.aliyun.com/document_detail/198106.html">DbType parameter description</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        public Builder instanceType(String instanceType) {
            this.putQueryParameter("InstanceType", instanceType);
            this.instanceType = instanceType;
            return this;
        }

        /**
         * <ul>
         * <li>0: username and password logon.</li>
         * <li>1: password-only (Redis).</li>
         * <li>2: password-free logon (Redis).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder loginType(Integer loginType) {
            this.putQueryParameter("LoginType", loginType);
            this.loginType = loginType;
            return this;
        }

        /**
         * <p>The network type. Valid values:</p>
         * <ul>
         * <li><strong>CLASSIC</strong>: classic network.</li>
         * <li><strong>VPC</strong>: VPC network.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>VPC</p>
         */
        public Builder networkType(String networkType) {
            this.putQueryParameter("NetworkType", networkType);
            this.networkType = networkType;
            return this;
        }

        /**
         * <p>The database connection port.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        public Builder port(Integer port) {
            this.putQueryParameter("Port", port);
            this.port = port;
            return this;
        }

        /**
         * <p>The query timeout period. Unit: seconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7200</p>
         */
        public Builder queryTimeout(Integer queryTimeout) {
            this.putQueryParameter("QueryTimeout", queryTimeout);
            this.queryTimeout = queryTimeout;
            return this;
        }

        /**
         * <p>The ARN of the authorized role in the target account, used for cross-tenant registration.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1760865*********:role/dms-role-arn</p>
         */
        public Builder roleArn(String roleArn) {
            this.putQueryParameter("RoleArn", roleArn);
            this.roleArn = roleArn;
            return this;
        }

        /**
         * <p>If you want to enable the security collaboration feature, you must specify the security rule set (GroupName) for the instance. You can call the <a href="https://help.aliyun.com/document_detail/465940.html">ListStandardGroups</a> or <a href="https://help.aliyun.com/document_detail/465826.html">GetInstance</a> operation to obtain this value.</p>
         * 
         * <strong>example:</strong>
         * <p>Finance-Production.</p>
         */
        public Builder safeRule(String safeRule) {
            this.putQueryParameter("SafeRule", safeRule);
            this.safeRule = safeRule;
            return this;
        }

        /**
         * <p>The SID of the instance.</p>
         * <blockquote>
         * <p>This parameter is required if InstanceType is set to ORACLE.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>testSid</p>
         */
        public Builder sid(String sid) {
            this.putQueryParameter("Sid", sid);
            this.sid = sid;
            return this;
        }

        /**
         * <p>Specifies whether to skip the connectivity test for the instance. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Skip.</li>
         * <li><strong>false</strong>: Do not skip.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder skipTest(Boolean skipTest) {
            this.putQueryParameter("SkipTest", skipTest);
            this.skipTest = skipTest;
            return this;
        }

        /**
         * <p>The ID of the data classification template. You can call the <a href="https://help.aliyun.com/document_detail/465947.html">ListClassificationTemplates</a> operation to obtain this value.</p>
         * 
         * <strong>example:</strong>
         * <p>31***</p>
         */
        public Builder templateId(Long templateId) {
            this.putQueryParameter("TemplateId", templateId);
            this.templateId = templateId;
            return this;
        }

        /**
         * <p>The categorization templatetype. You can call the <a href="https://help.aliyun.com/document_detail/465947.html">ListClassificationTemplates</a> operation to obtain this value.</p>
         * 
         * <strong>example:</strong>
         * <p>INNER</p>
         */
        public Builder templateType(String templateType) {
            this.putQueryParameter("TemplateType", templateType);
            this.templateType = templateType;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <blockquote>
         * <p>You can find the tenant ID by hovering over the profile icon in the upper-right corner of the DMS console.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>23****</p>
         */
        public Builder tid(Long tid) {
            this.putQueryParameter("Tid", tid);
            this.tid = tid;
            return this;
        }

        /**
         * <p>Specifies whether to enable cross-instance query. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disable.</li>
         * <li><strong>1</strong>: Enable.</li>
         * </ul>
         * <blockquote>
         * <p>Supported database types: MySQL, SQL Server, PostgreSQL, PolarDB for PostgreSQL (Oracle-Compatible), and Redis.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder useDsql(Integer useDsql) {
            this.putQueryParameter("UseDsql", useDsql);
            this.useDsql = useDsql;
            return this;
        }

        /**
         * <p>Specifies whether to enable SSL connection. After SSL is enabled, DMS connects to the database over SSL. The database must have SSL enabled before you use this parameter. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Default value (DMS and the database service automatically negotiate whether to enable SSL). The system automatically identifies whether the target database has SSL enabled. If SSL is enabled, DMS connects to the database over SSL. Otherwise, DMS connects through a regular method.</li>
         * <li><strong>1</strong>: Enable SSL connection. If the database does not have SSL enabled, this parameter does not take effect.</li>
         * <li><strong>-1</strong>: Disable SSL connection.</li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>This configuration item is available only when the database type is MySQL or Redis.</li>
         * <li>SSL (Secure Sockets Layer) encrypts network Connections at the transport layer, improving the security and integrity of communication data, but increases network connection response time.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder useSsl(Integer useSsl) {
            this.putQueryParameter("UseSsl", useSsl);
            this.useSsl = useSsl;
            return this;
        }

        /**
         * <p>The instance ID of the VPC.</p>
         * <blockquote>
         * <p>This parameter is required if InstanceSource is set to VPC_IDC.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>vpc-2zef4o1hu7ljd****</p>
         */
        public Builder vpcId(String vpcId) {
            this.putQueryParameter("VpcId", vpcId);
            this.vpcId = vpcId;
            return this;
        }

        @Override
        public AddInstanceRequest build() {
            return new AddInstanceRequest(this);
        } 

    } 

}
