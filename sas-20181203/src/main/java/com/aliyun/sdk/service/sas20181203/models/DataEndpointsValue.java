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
 * {@link DataEndpointsValue} extends {@link TeaModel}
 *
 * <p>DataEndpointsValue</p>
 */
public class DataEndpointsValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ShareEndpoint")
    private String shareEndpoint;

    @com.aliyun.core.annotation.NameInMap("VpcEndpoint")
    private String vpcEndpoint;

    private DataEndpointsValue(Builder builder) {
        this.shareEndpoint = builder.shareEndpoint;
        this.vpcEndpoint = builder.vpcEndpoint;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DataEndpointsValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return shareEndpoint
     */
    public String getShareEndpoint() {
        return this.shareEndpoint;
    }

    /**
     * @return vpcEndpoint
     */
    public String getVpcEndpoint() {
        return this.vpcEndpoint;
    }

    public static final class Builder {
        private String shareEndpoint; 
        private String vpcEndpoint; 

        private Builder() {
        } 

        private Builder(DataEndpointsValue model) {
            this.shareEndpoint = model.shareEndpoint;
            this.vpcEndpoint = model.vpcEndpoint;
        } 

        /**
         * <p>The shared public network access endpoint domain name, which is used to call the service API of the management center over the Internet.</p>
         * 
         * <strong>example:</strong>
         * <p>tds.cn-hangzhou.aliyuncs.com</p>
         */
        public Builder shareEndpoint(String shareEndpoint) {
            this.shareEndpoint = shareEndpoint;
            return this;
        }

        /**
         * <p>The VPC internal network access endpoint domain name, which is used to call the service API of the management center from the VPC internal network. This endpoint is paired with the ShareEndpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-endpoint.example.com</p>
         */
        public Builder vpcEndpoint(String vpcEndpoint) {
            this.vpcEndpoint = vpcEndpoint;
            return this;
        }

        public DataEndpointsValue build() {
            return new DataEndpointsValue(this);
        } 

    } 

}
