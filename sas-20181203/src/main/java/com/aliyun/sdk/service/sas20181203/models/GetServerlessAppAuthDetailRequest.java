// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GetServerlessAppAuthDetailRequest} extends {@link RequestModel}
 *
 * <p>GetServerlessAppAuthDetailRequest</p>
 */
public class GetServerlessAppAuthDetailRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppId")
    private String appId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppRegionId")
    private String appRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MachineType")
    private String machineType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VendorType")
    private String vendorType;

    private GetServerlessAppAuthDetailRequest(Builder builder) {
        super(builder);
        this.appId = builder.appId;
        this.appRegionId = builder.appRegionId;
        this.machineType = builder.machineType;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.vendorType = builder.vendorType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetServerlessAppAuthDetailRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appId
     */
    public String getAppId() {
        return this.appId;
    }

    /**
     * @return appRegionId
     */
    public String getAppRegionId() {
        return this.appRegionId;
    }

    /**
     * @return machineType
     */
    public String getMachineType() {
        return this.machineType;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return vendorType
     */
    public String getVendorType() {
        return this.vendorType;
    }

    public static final class Builder extends Request.Builder<GetServerlessAppAuthDetailRequest, Builder> {
        private String appId; 
        private String appRegionId; 
        private String machineType; 
        private Long resourceDirectoryAccountId; 
        private String vendorType; 

        private Builder() {
            super();
        } 

        private Builder(GetServerlessAppAuthDetailRequest request) {
            super(request);
            this.appId = request.appId;
            this.appRegionId = request.appRegionId;
            this.machineType = request.machineType;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.vendorType = request.vendorType;
        } 

        /**
         * <p>The ID of the Serverless App Engine (SAE) application. You can call the <a href="~~ListMachineApps~~">ListMachineApps</a> operation to obtain the application ID. This parameter is required. If you do not specify this parameter, the API returns an HTTP 400 error with the error code missingParams.</p>
         * 
         * <strong>example:</strong>
         * <p>3de9f2ac-f***769226df</p>
         */
        public Builder appId(String appId) {
            this.putQueryParameter("AppId", appId);
            this.appId = appId;
            return this;
        }

        /**
         * <p>The region ID of the application. This parameter is required. If you do not specify this parameter, the API returns an HTTP 400 error with the error code missingParams.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder appRegionId(String appRegionId) {
            this.putQueryParameter("AppRegionId", appRegionId);
            this.appRegionId = appRegionId;
            return this;
        }

        /**
         * <p>The server type. Valid values:</p>
         * <ul>
         * <li><strong>RunD</strong></li>
         * <li><strong>ECI</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RunD</p>
         */
        public Builder machineType(String machineType) {
            this.putQueryParameter("MachineType", machineType);
            this.machineType = machineType;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account.</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The cloud service to which the application belongs. Valid values:</p>
         * <ul>
         * <li><strong>ASK</strong></li>
         * <li><strong>SAE</strong></li>
         * <li><strong>ACS</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SAE</p>
         */
        public Builder vendorType(String vendorType) {
            this.putQueryParameter("VendorType", vendorType);
            this.vendorType = vendorType;
            return this;
        }

        @Override
        public GetServerlessAppAuthDetailRequest build() {
            return new GetServerlessAppAuthDetailRequest(this);
        } 

    } 

}
