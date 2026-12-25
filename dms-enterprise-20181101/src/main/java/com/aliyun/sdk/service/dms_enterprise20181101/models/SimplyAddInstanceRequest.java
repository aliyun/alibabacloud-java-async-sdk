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
 * {@link SimplyAddInstanceRequest} extends {@link RequestModel}
 *
 * <p>SimplyAddInstanceRequest</p>
 */
public class SimplyAddInstanceRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DatabasePassword")
    @com.aliyun.core.annotation.Validation(required = true)
    private String databasePassword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DatabaseUser")
    @com.aliyun.core.annotation.Validation(required = true)
    private String databaseUser;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Host")
    private String host;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceRegion")
    private String instanceRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Port")
    private Integer port;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RealLoginUserUid")
    private String realLoginUserUid;

    private SimplyAddInstanceRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.databasePassword = builder.databasePassword;
        this.databaseUser = builder.databaseUser;
        this.host = builder.host;
        this.instanceId = builder.instanceId;
        this.instanceRegion = builder.instanceRegion;
        this.port = builder.port;
        this.realLoginUserUid = builder.realLoginUserUid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SimplyAddInstanceRequest create() {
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
     * @return host
     */
    public String getHost() {
        return this.host;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return instanceRegion
     */
    public String getInstanceRegion() {
        return this.instanceRegion;
    }

    /**
     * @return port
     */
    public Integer getPort() {
        return this.port;
    }

    /**
     * @return realLoginUserUid
     */
    public String getRealLoginUserUid() {
        return this.realLoginUserUid;
    }

    public static final class Builder extends Request.Builder<SimplyAddInstanceRequest, Builder> {
        private String regionId; 
        private String databasePassword; 
        private String databaseUser; 
        private String host; 
        private String instanceId; 
        private String instanceRegion; 
        private Integer port; 
        private String realLoginUserUid; 

        private Builder() {
            super();
        } 

        private Builder(SimplyAddInstanceRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.databasePassword = request.databasePassword;
            this.databaseUser = request.databaseUser;
            this.host = request.host;
            this.instanceId = request.instanceId;
            this.instanceRegion = request.instanceRegion;
            this.port = request.port;
            this.realLoginUserUid = request.realLoginUserUid;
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
         * <p>The database password.</p>
         * <p>This parameter is required.</p>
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
         * <p>The database username.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>abc</p>
         */
        public Builder databaseUser(String databaseUser) {
            this.putQueryParameter("DatabaseUser", databaseUser);
            this.databaseUser = databaseUser;
            return this;
        }

        /**
         * <p>The database endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>192.XXX.0.56</p>
         */
        public Builder host(String host) {
            this.putQueryParameter("Host", host);
            this.host = host;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud instance resource.</p>
         * 
         * <strong>example:</strong>
         * <p>rm****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The region where the instance is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder instanceRegion(String instanceRegion) {
            this.putQueryParameter("InstanceRegion", instanceRegion);
            this.instanceRegion = instanceRegion;
            return this;
        }

        /**
         * <p>The connection port of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>5432</p>
         */
        public Builder port(Integer port) {
            this.putQueryParameter("Port", port);
            this.port = port;
            return this;
        }

        /**
         * <p>The UID of the Alibaba Cloud account of the user who actually calls the API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>21400447956867****</p>
         */
        public Builder realLoginUserUid(String realLoginUserUid) {
            this.putQueryParameter("RealLoginUserUid", realLoginUserUid);
            this.realLoginUserUid = realLoginUserUid;
            return this;
        }

        @Override
        public SimplyAddInstanceRequest build() {
            return new SimplyAddInstanceRequest(this);
        } 

    } 

}
