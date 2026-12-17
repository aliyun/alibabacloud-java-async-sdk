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
         * ShareEndpoint.
         */
        public Builder shareEndpoint(String shareEndpoint) {
            this.shareEndpoint = shareEndpoint;
            return this;
        }

        /**
         * VpcEndpoint.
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
