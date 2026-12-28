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
 * {@link AgenticResourceOwner} extends {@link TeaModel}
 *
 * <p>AgenticResourceOwner</p>
 */
public class AgenticResourceOwner extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CatalogAlias")
    private String catalogAlias;

    @com.aliyun.core.annotation.NameInMap("CatalogDataSourceType")
    private String catalogDataSourceType;

    @com.aliyun.core.annotation.NameInMap("CatalogEnvType")
    private String catalogEnvType;

    @com.aliyun.core.annotation.NameInMap("CatalogHost")
    private String catalogHost;

    @com.aliyun.core.annotation.NameInMap("CatalogPort")
    private String catalogPort;

    @com.aliyun.core.annotation.NameInMap("CatalogUuid")
    private String catalogUuid;

    @com.aliyun.core.annotation.NameInMap("DataSourceUuid")
    private String dataSourceUuid;

    @com.aliyun.core.annotation.NameInMap("DatabaseQualifiedName")
    private String databaseQualifiedName;

    @com.aliyun.core.annotation.NameInMap("DatabaseUuid")
    private String databaseUuid;

    @com.aliyun.core.annotation.NameInMap("GrantBy")
    private String grantBy;

    @com.aliyun.core.annotation.NameInMap("GrantFrom")
    private String grantFrom;

    @com.aliyun.core.annotation.NameInMap("OwnerPrincipalId")
    private String ownerPrincipalId;

    @com.aliyun.core.annotation.NameInMap("OwnerPrincipalType")
    private String ownerPrincipalType;

    @com.aliyun.core.annotation.NameInMap("ResourceType")
    private String resourceType;

    private AgenticResourceOwner(Builder builder) {
        this.catalogAlias = builder.catalogAlias;
        this.catalogDataSourceType = builder.catalogDataSourceType;
        this.catalogEnvType = builder.catalogEnvType;
        this.catalogHost = builder.catalogHost;
        this.catalogPort = builder.catalogPort;
        this.catalogUuid = builder.catalogUuid;
        this.dataSourceUuid = builder.dataSourceUuid;
        this.databaseQualifiedName = builder.databaseQualifiedName;
        this.databaseUuid = builder.databaseUuid;
        this.grantBy = builder.grantBy;
        this.grantFrom = builder.grantFrom;
        this.ownerPrincipalId = builder.ownerPrincipalId;
        this.ownerPrincipalType = builder.ownerPrincipalType;
        this.resourceType = builder.resourceType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AgenticResourceOwner create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return catalogAlias
     */
    public String getCatalogAlias() {
        return this.catalogAlias;
    }

    /**
     * @return catalogDataSourceType
     */
    public String getCatalogDataSourceType() {
        return this.catalogDataSourceType;
    }

    /**
     * @return catalogEnvType
     */
    public String getCatalogEnvType() {
        return this.catalogEnvType;
    }

    /**
     * @return catalogHost
     */
    public String getCatalogHost() {
        return this.catalogHost;
    }

    /**
     * @return catalogPort
     */
    public String getCatalogPort() {
        return this.catalogPort;
    }

    /**
     * @return catalogUuid
     */
    public String getCatalogUuid() {
        return this.catalogUuid;
    }

    /**
     * @return dataSourceUuid
     */
    public String getDataSourceUuid() {
        return this.dataSourceUuid;
    }

    /**
     * @return databaseQualifiedName
     */
    public String getDatabaseQualifiedName() {
        return this.databaseQualifiedName;
    }

    /**
     * @return databaseUuid
     */
    public String getDatabaseUuid() {
        return this.databaseUuid;
    }

    /**
     * @return grantBy
     */
    public String getGrantBy() {
        return this.grantBy;
    }

    /**
     * @return grantFrom
     */
    public String getGrantFrom() {
        return this.grantFrom;
    }

    /**
     * @return ownerPrincipalId
     */
    public String getOwnerPrincipalId() {
        return this.ownerPrincipalId;
    }

    /**
     * @return ownerPrincipalType
     */
    public String getOwnerPrincipalType() {
        return this.ownerPrincipalType;
    }

    /**
     * @return resourceType
     */
    public String getResourceType() {
        return this.resourceType;
    }

    public static final class Builder {
        private String catalogAlias; 
        private String catalogDataSourceType; 
        private String catalogEnvType; 
        private String catalogHost; 
        private String catalogPort; 
        private String catalogUuid; 
        private String dataSourceUuid; 
        private String databaseQualifiedName; 
        private String databaseUuid; 
        private String grantBy; 
        private String grantFrom; 
        private String ownerPrincipalId; 
        private String ownerPrincipalType; 
        private String resourceType; 

        private Builder() {
        } 

        private Builder(AgenticResourceOwner model) {
            this.catalogAlias = model.catalogAlias;
            this.catalogDataSourceType = model.catalogDataSourceType;
            this.catalogEnvType = model.catalogEnvType;
            this.catalogHost = model.catalogHost;
            this.catalogPort = model.catalogPort;
            this.catalogUuid = model.catalogUuid;
            this.dataSourceUuid = model.dataSourceUuid;
            this.databaseQualifiedName = model.databaseQualifiedName;
            this.databaseUuid = model.databaseUuid;
            this.grantBy = model.grantBy;
            this.grantFrom = model.grantFrom;
            this.ownerPrincipalId = model.ownerPrincipalId;
            this.ownerPrincipalType = model.ownerPrincipalType;
            this.resourceType = model.resourceType;
        } 

        /**
         * <p>实例别名，来自资源所属 Catalog 的展示属性，仅用于前端展示，与数据权限列表对齐。仅「我的资产 / 负责的资源」查询场景回填，其余场景为 null</p>
         * 
         * <strong>example:</strong>
         * <p>生产库</p>
         */
        public Builder catalogAlias(String catalogAlias) {
            this.catalogAlias = catalogAlias;
            return this;
        }

        /**
         * <p>实例数据源类型，仅用于前端展示。仅「我的资产 / 负责的资源」查询场景回填，其余场景为 null</p>
         * 
         * <strong>example:</strong>
         * <p>MYSQL</p>
         */
        public Builder catalogDataSourceType(String catalogDataSourceType) {
            this.catalogDataSourceType = catalogDataSourceType;
            return this;
        }

        /**
         * <p>实例环境类型，仅用于前端展示。仅「我的资产 / 负责的资源」查询场景回填，其余场景为 null</p>
         * 
         * <strong>example:</strong>
         * <p>prod</p>
         */
        public Builder catalogEnvType(String catalogEnvType) {
            this.catalogEnvType = catalogEnvType;
            return this;
        }

        /**
         * <p>实例 host，仅用于前端展示；内置示例数据源会脱敏为 ******。仅「我的资产 / 负责的资源」查询场景回填，其余场景为 null</p>
         * 
         * <strong>example:</strong>
         * <p>rm-xxxxxxxx.mysql.rds.aliyuncs.com</p>
         */
        public Builder catalogHost(String catalogHost) {
            this.catalogHost = catalogHost;
            return this;
        }

        /**
         * <p>实例 port，仅用于前端展示；内置示例数据源会脱敏为 ******。仅「我的资产 / 负责的资源」查询场景回填，其余场景为 null</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        public Builder catalogPort(String catalogPort) {
            this.catalogPort = catalogPort;
            return this;
        }

        /**
         * <p>资源所属 Catalog 的 uuid</p>
         * 
         * <strong>example:</strong>
         * <p>mc-HZ-5d9fbt8wW4AnGZNddXg4f</p>
         */
        public Builder catalogUuid(String catalogUuid) {
            this.catalogUuid = catalogUuid;
            return this;
        }

        /**
         * <p>资源所属实例数据源 uuid，仅用于前端展示与实例定位，非敏感连接信息不脱敏。仅「我的资产 / 负责的资源」查询场景回填，其余场景为 null</p>
         * 
         * <strong>example:</strong>
         * <p>dsc-HZ-3f2b9a7c1d</p>
         */
        public Builder dataSourceUuid(String dataSourceUuid) {
            this.dataSourceUuid = dataSourceUuid;
            return this;
        }

        /**
         * <p>库限定名，仅 ResourceType=DATABASE 且下游回填时有值，便于前端直接展示。MySQL 系为库名本身，PostgreSQL / SQL Server 系为 库名.Schema 名</p>
         * 
         * <strong>example:</strong>
         * <p>finance.public</p>
         */
        public Builder databaseQualifiedName(String databaseQualifiedName) {
            this.databaseQualifiedName = databaseQualifiedName;
            return this;
        }

        /**
         * <p>库 uuid，仅 ResourceType=DATABASE 时有值</p>
         * 
         * <strong>example:</strong>
         * <p>md-HZ-vXR1ezNGjiDjiV13Gos1N</p>
         */
        public Builder databaseUuid(String databaseUuid) {
            this.databaseUuid = databaseUuid;
            return this;
        }

        /**
         * <p>登记该归属关系的操作人主体 id。查「我的资产」场景下游不返回该字段，为 null</p>
         * 
         * <strong>example:</strong>
         * <p>usr_6ieggks7zuy6gpfdmgzsjdso</p>
         */
        public Builder grantBy(String grantBy) {
            this.grantBy = grantBy;
            return this;
        }

        /**
         * <p>归属来源渠道。CONSOLE=控制台人工登记；其余值由系统内建归属写入。查「我的资产」场景下游不返回该字段，为 null</p>
         * 
         * <strong>example:</strong>
         * <p>CONSOLE</p>
         */
        public Builder grantFrom(String grantFrom) {
            this.grantFrom = grantFrom;
            return this;
        }

        /**
         * <p>Owner 主体 id（usr_ / agt_ 前缀的网关内部主体 id，非阿里云 uid）</p>
         * 
         * <strong>example:</strong>
         * <p>usr_wlwp5a7uruanebg5bbdqqf5n</p>
         */
        public Builder ownerPrincipalId(String ownerPrincipalId) {
            this.ownerPrincipalId = ownerPrincipalId;
            return this;
        }

        /**
         * <p>Owner 主体类型。USER=人类用户；AGENT=托管 Agent</p>
         * 
         * <strong>example:</strong>
         * <p>USER</p>
         */
        public Builder ownerPrincipalType(String ownerPrincipalType) {
            this.ownerPrincipalType = ownerPrincipalType;
            return this;
        }

        /**
         * <p>归属层级。INSTANCE=实例级归属（坐标只有 CatalogUuid）；DATABASE=库级归属（坐标为 CatalogUuid + DatabaseUuid）</p>
         * 
         * <strong>example:</strong>
         * <p>DATABASE</p>
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        public AgenticResourceOwner build() {
            return new AgenticResourceOwner(this);
        } 

    } 

}
