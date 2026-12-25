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
 * {@link TestInstanceConnectionRequest} extends {@link RequestModel}
 *
 * <p>TestInstanceConnectionRequest</p>
 */
public class TestInstanceConnectionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Account")
    private String account;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DbType")
    private String dbType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Host")
    private String host;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceResourceId")
    private String instanceResourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceSource")
    private String instanceSource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Password")
    private String password;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Port")
    private String port;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Region")
    private String region;

    private TestInstanceConnectionRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.account = builder.account;
        this.dbType = builder.dbType;
        this.host = builder.host;
        this.id = builder.id;
        this.instanceResourceId = builder.instanceResourceId;
        this.instanceSource = builder.instanceSource;
        this.password = builder.password;
        this.port = builder.port;
        this.region = builder.region;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TestInstanceConnectionRequest create() {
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
     * @return account
     */
    public String getAccount() {
        return this.account;
    }

    /**
     * @return dbType
     */
    public String getDbType() {
        return this.dbType;
    }

    /**
     * @return host
     */
    public String getHost() {
        return this.host;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return instanceResourceId
     */
    public String getInstanceResourceId() {
        return this.instanceResourceId;
    }

    /**
     * @return instanceSource
     */
    public String getInstanceSource() {
        return this.instanceSource;
    }

    /**
     * @return password
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * @return port
     */
    public String getPort() {
        return this.port;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    public static final class Builder extends Request.Builder<TestInstanceConnectionRequest, Builder> {
        private String regionId; 
        private String account; 
        private String dbType; 
        private String host; 
        private String id; 
        private String instanceResourceId; 
        private String instanceSource; 
        private String password; 
        private String port; 
        private String region; 

        private Builder() {
            super();
        } 

        private Builder(TestInstanceConnectionRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.account = request.account;
            this.dbType = request.dbType;
            this.host = request.host;
            this.id = request.id;
            this.instanceResourceId = request.instanceResourceId;
            this.instanceSource = request.instanceSource;
            this.password = request.password;
            this.port = request.port;
            this.region = request.region;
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
         * <p>The name of the account.</p>
         * 
         * <strong>example:</strong>
         * <p>1878076129455271</p>
         */
        public Builder account(String account) {
            this.putQueryParameter("Account", account);
            this.account = account;
            return this;
        }

        /**
         * <p>The database type. For valid values, see <a href="https://help.aliyun.com/document_detail/198106.html">DbType parameter description</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>polardb</p>
         */
        public Builder dbType(String dbType) {
            this.putQueryParameter("DbType", dbType);
            this.dbType = dbType;
            return this;
        }

        /**
         * <p>The connection endpoint of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>xxx.mysql.rds.aliyuncs.com</p>
         */
        public Builder host(String host) {
            this.putQueryParameter("Host", host);
            this.host = host;
            return this;
        }

        /**
         * <p>The ID of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>24***</p>
         */
        public Builder id(String id) {
            this.putQueryParameter("Id", id);
            this.id = id;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud database instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp1p****</p>
         */
        public Builder instanceResourceId(String instanceResourceId) {
            this.putQueryParameter("InstanceResourceId", instanceResourceId);
            this.instanceResourceId = instanceResourceId;
            return this;
        }

        /**
         * <p>The source of the instance.</p>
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
         * <p>The database password.</p>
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
         * <p>The connection port of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        public Builder port(String port) {
            this.putQueryParameter("Port", port);
            this.port = port;
            return this;
        }

        /**
         * <p>The region ID of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("Region", region);
            this.region = region;
            return this;
        }

        @Override
        public TestInstanceConnectionRequest build() {
            return new TestInstanceConnectionRequest(this);
        } 

    } 

}
