// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetEcsQuotaUsageRequest} extends {@link RequestModel}
 *
 * <p>GetEcsQuotaUsageRequest</p>
 */
public class GetEcsQuotaUsageRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("nickname")
    @com.aliyun.core.annotation.Validation(required = true)
    private String nickname;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("aggMethod")
    private String aggMethod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("from")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long from;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("subQuotaNickname")
    private String subQuotaNickname;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("to")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long to;

    private GetEcsQuotaUsageRequest(Builder builder) {
        super(builder);
        this.nickname = builder.nickname;
        this.aggMethod = builder.aggMethod;
        this.from = builder.from;
        this.region = builder.region;
        this.subQuotaNickname = builder.subQuotaNickname;
        this.tenantId = builder.tenantId;
        this.to = builder.to;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEcsQuotaUsageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return nickname
     */
    public String getNickname() {
        return this.nickname;
    }

    /**
     * @return aggMethod
     */
    public String getAggMethod() {
        return this.aggMethod;
    }

    /**
     * @return from
     */
    public Long getFrom() {
        return this.from;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return subQuotaNickname
     */
    public String getSubQuotaNickname() {
        return this.subQuotaNickname;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    /**
     * @return to
     */
    public Long getTo() {
        return this.to;
    }

    public static final class Builder extends Request.Builder<GetEcsQuotaUsageRequest, Builder> {
        private String nickname; 
        private String aggMethod; 
        private Long from; 
        private String region; 
        private String subQuotaNickname; 
        private String tenantId; 
        private Long to; 

        private Builder() {
            super();
        } 

        private Builder(GetEcsQuotaUsageRequest request) {
            super(request);
            this.nickname = request.nickname;
            this.aggMethod = request.aggMethod;
            this.from = request.from;
            this.region = request.region;
            this.subQuotaNickname = request.subQuotaNickname;
            this.tenantId = request.tenantId;
            this.to = request.to;
        } 

        /**
         * <p>The name of the ECS quota. This name is used to locate the request path and permission resources. The usage is calculated based on the tenant and region of the current call.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_ecs_quota</p>
         */
        public Builder nickname(String nickname) {
            this.putPathParameter("nickname", nickname);
            this.nickname = nickname;
            return this;
        }

        /**
         * <p>The metric aggregation method. Valid values: avg (average value, default) and max (maximum value).</p>
         * 
         * <strong>example:</strong>
         * <p>avg</p>
         */
        public Builder aggMethod(String aggMethod) {
            this.putQueryParameter("aggMethod", aggMethod);
            this.aggMethod = aggMethod;
            return this;
        }

        /**
         * <p>The start time of the query. The time is a UNIX timestamp in seconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000</p>
         */
        public Builder from(Long from) {
            this.putQueryParameter("from", from);
            this.from = from;
            return this;
        }

        /**
         * <p>The region ID. The server uses the region in the context of the current call.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>The name of the sub-quota. The current implementation aggregates data by tenant and region. This parameter is not used for filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>example_subquota</p>
         */
        public Builder subQuotaNickname(String subQuotaNickname) {
            this.putQueryParameter("subQuotaNickname", subQuotaNickname);
            this.subQuotaNickname = subQuotaNickname;
            return this;
        }

        /**
         * <p>The tenant ID. The server uses the tenant associated with the current call.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        /**
         * <p>The end time of the query. The time is a UNIX timestamp in seconds. The end time must be later than the start time, and the time range cannot exceed 7 days.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1793523600</p>
         */
        public Builder to(Long to) {
            this.putQueryParameter("to", to);
            this.to = to;
            return this;
        }

        @Override
        public GetEcsQuotaUsageRequest build() {
            return new GetEcsQuotaUsageRequest(this);
        } 

    } 

}
