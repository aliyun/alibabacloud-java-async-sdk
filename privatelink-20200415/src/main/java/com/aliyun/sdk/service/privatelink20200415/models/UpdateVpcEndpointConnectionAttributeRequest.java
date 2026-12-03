// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.privatelink20200415.models;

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
 * {@link UpdateVpcEndpointConnectionAttributeRequest} extends {@link RequestModel}
 *
 * <p>UpdateVpcEndpointConnectionAttributeRequest</p>
 */
public class UpdateVpcEndpointConnectionAttributeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Bandwidth")
    @com.aliyun.core.annotation.Validation(maximum = 2147483647)
    private Integer bandwidth;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndpointId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String endpointId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serviceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TrafficControlMode")
    private String trafficControlMode;

    private UpdateVpcEndpointConnectionAttributeRequest(Builder builder) {
        super(builder);
        this.bandwidth = builder.bandwidth;
        this.clientToken = builder.clientToken;
        this.dryRun = builder.dryRun;
        this.endpointId = builder.endpointId;
        this.regionId = builder.regionId;
        this.serviceId = builder.serviceId;
        this.trafficControlMode = builder.trafficControlMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateVpcEndpointConnectionAttributeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bandwidth
     */
    public Integer getBandwidth() {
        return this.bandwidth;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return endpointId
     */
    public String getEndpointId() {
        return this.endpointId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return serviceId
     */
    public String getServiceId() {
        return this.serviceId;
    }

    /**
     * @return trafficControlMode
     */
    public String getTrafficControlMode() {
        return this.trafficControlMode;
    }

    public static final class Builder extends Request.Builder<UpdateVpcEndpointConnectionAttributeRequest, Builder> {
        private Integer bandwidth; 
        private String clientToken; 
        private Boolean dryRun; 
        private String endpointId; 
        private String regionId; 
        private String serviceId; 
        private String trafficControlMode; 

        private Builder() {
            super();
        } 

        private Builder(UpdateVpcEndpointConnectionAttributeRequest request) {
            super(request);
            this.bandwidth = request.bandwidth;
            this.clientToken = request.clientToken;
            this.dryRun = request.dryRun;
            this.endpointId = request.endpointId;
            this.regionId = request.regionId;
            this.serviceId = request.serviceId;
            this.trafficControlMode = request.trafficControlMode;
        } 

        /**
         * <p>The bandwidth of the endpoint connection. Unit: Mbit/s.</p>
         * <blockquote>
         * <p>The valid values vary based on the type of service resource:</p>
         * <ul>
         * <li>NLB: 100 to 50000.</li>
         * <li>ALB: 100 to 25000.</li>
         * <li>CLB: 100 to 10240. Default value: 3072.</li>
         * <li>GWLB: 100 to 25000.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>3072</p>
         */
        public Builder bandwidth(Integer bandwidth) {
            this.putQueryParameter("Bandwidth", bandwidth);
            this.bandwidth = bandwidth;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request.</p>
         * <p>You can use the client to generate the value, but you must make sure that it is unique among different requests. The <strong>ClientToken</strong> value can contain only ASCII characters.</p>
         * 
         * <strong>example:</strong>
         * <p>0c593ea1-3bea-11e9-b96b-88e9fe637760</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies whether to perform only a dry run, without performing the actual request. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: performs only a dry run. The system checks the request for potential issues, including missing parameter values, incorrect request syntax, and service limits. If the request fails the dry run, an error message is returned. If the request passes the dry run, the <code>DryRunOperation</code> error code is returned.</li>
         * <li><strong>false</strong> (default): performs a dry run and performs the actual request. If the request passes the dry run, an HTTP 2xx status code is returned and the operation is performed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The endpoint ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ep-hp33b2e43fays7s8****</p>
         */
        public Builder endpointId(String endpointId) {
            this.putQueryParameter("EndpointId", endpointId);
            this.endpointId = endpointId;
            return this;
        }

        /**
         * <p>The region ID of the endpoint connection bandwidth that you want to modify.
         * You can call the <a href="https://help.aliyun.com/document_detail/120468.html">DescribeRegions</a> operation to query the most recent region list.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>eu-west-1</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The endpoint service ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>epsrv-hp3vpx8yqxblby3i****</p>
         */
        public Builder serviceId(String serviceId) {
            this.putQueryParameter("ServiceId", serviceId);
            this.serviceId = serviceId;
            return this;
        }

        /**
         * <ul>
         * <li><p>Scalability: auto scaling. In this mode, the bandwidth configured for the endpoint connection does not take effect.</p>
         * </li>
         * <li><p>BandwidthLimit: supports setting a bandwidth upper limit for the endpoint connection. The bandwidth upper limit is the value of Bandwidth.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>When the service resource is NLB, TrafficControlMode is set to Scalability by default. You can set it to BandwidthLimit and modify the Bandwidth value to provide a bandwidth upper limit.</li>
         * <li>When the service resource is CLB, TrafficControlMode can only be set to BandwidthLimit, which indicates that the service consumer provides a default rate limit for each endpoint.</li>
         * <li>When the service resource is GWLB, TrafficControlMode can only be set to Scalability.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>BandwidthLimit</p>
         */
        public Builder trafficControlMode(String trafficControlMode) {
            this.putQueryParameter("TrafficControlMode", trafficControlMode);
            this.trafficControlMode = trafficControlMode;
            return this;
        }

        @Override
        public UpdateVpcEndpointConnectionAttributeRequest build() {
            return new UpdateVpcEndpointConnectionAttributeRequest(this);
        } 

    } 

}
