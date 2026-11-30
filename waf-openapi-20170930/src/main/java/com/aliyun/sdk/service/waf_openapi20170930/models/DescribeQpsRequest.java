// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20170930.models;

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
 * {@link DescribeQpsRequest} extends {@link RequestModel}
 *
 * <p>DescribeQpsRequest</p>
 */
public class DescribeQpsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domain")
    private String domain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndMillisecond")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long endMillisecond;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Field")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> field;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Interval")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer interval;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartMillisecond")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long startMillisecond;

    private DescribeQpsRequest(Builder builder) {
        super(builder);
        this.domain = builder.domain;
        this.endMillisecond = builder.endMillisecond;
        this.field = builder.field;
        this.instanceId = builder.instanceId;
        this.interval = builder.interval;
        this.region = builder.region;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.startMillisecond = builder.startMillisecond;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeQpsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }

    /**
     * @return endMillisecond
     */
    public Long getEndMillisecond() {
        return this.endMillisecond;
    }

    /**
     * @return field
     */
    public java.util.List<String> getField() {
        return this.field;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return interval
     */
    public Integer getInterval() {
        return this.interval;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return startMillisecond
     */
    public Long getStartMillisecond() {
        return this.startMillisecond;
    }

    public static final class Builder extends Request.Builder<DescribeQpsRequest, Builder> {
        private String domain; 
        private Long endMillisecond; 
        private java.util.List<String> field; 
        private String instanceId; 
        private Integer interval; 
        private String region; 
        private Long resourceOwnerId; 
        private Long startMillisecond; 

        private Builder() {
            super();
        } 

        private Builder(DescribeQpsRequest request) {
            super(request);
            this.domain = request.domain;
            this.endMillisecond = request.endMillisecond;
            this.field = request.field;
            this.instanceId = request.instanceId;
            this.interval = request.interval;
            this.region = request.region;
            this.resourceOwnerId = request.resourceOwnerId;
            this.startMillisecond = request.startMillisecond;
        } 

        /**
         * Domain.
         */
        public Builder domain(String domain) {
            this.putQueryParameter("Domain", domain);
            this.domain = domain;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder endMillisecond(Long endMillisecond) {
            this.putQueryParameter("EndMillisecond", endMillisecond);
            this.endMillisecond = endMillisecond;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder field(java.util.List<String> field) {
            this.putQueryParameter("Field", field);
            this.field = field;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder interval(Integer interval) {
            this.putQueryParameter("Interval", interval);
            this.interval = interval;
            return this;
        }

        /**
         * Region.
         */
        public Builder region(String region) {
            this.putQueryParameter("Region", region);
            this.region = region;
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
         * <p>This parameter is required.</p>
         */
        public Builder startMillisecond(Long startMillisecond) {
            this.putQueryParameter("StartMillisecond", startMillisecond);
            this.startMillisecond = startMillisecond;
            return this;
        }

        @Override
        public DescribeQpsRequest build() {
            return new DescribeQpsRequest(this);
        } 

    } 

}
