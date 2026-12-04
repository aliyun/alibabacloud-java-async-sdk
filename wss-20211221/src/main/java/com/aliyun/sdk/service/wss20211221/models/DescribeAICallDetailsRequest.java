// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wss20211221.models;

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
 * {@link DescribeAICallDetailsRequest} extends {@link RequestModel}
 *
 * <p>DescribeAICallDetailsRequest</p>
 */
public class DescribeAICallDetailsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizType")
    private String bizType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayRegion")
    private String gatewayRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelId")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String modelId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 50, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SearchRequestId")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String searchRequestId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WyIds")
    private java.util.List<String> wyIds;

    private DescribeAICallDetailsRequest(Builder builder) {
        super(builder);
        this.bizType = builder.bizType;
        this.endTime = builder.endTime;
        this.gatewayRegion = builder.gatewayRegion;
        this.modelId = builder.modelId;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.searchRequestId = builder.searchRequestId;
        this.startTime = builder.startTime;
        this.wyIds = builder.wyIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAICallDetailsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bizType
     */
    public String getBizType() {
        return this.bizType;
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return gatewayRegion
     */
    public String getGatewayRegion() {
        return this.gatewayRegion;
    }

    /**
     * @return modelId
     */
    public String getModelId() {
        return this.modelId;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return searchRequestId
     */
    public String getSearchRequestId() {
        return this.searchRequestId;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return wyIds
     */
    public java.util.List<String> getWyIds() {
        return this.wyIds;
    }

    public static final class Builder extends Request.Builder<DescribeAICallDetailsRequest, Builder> {
        private String bizType; 
        private String endTime; 
        private String gatewayRegion; 
        private String modelId; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String searchRequestId; 
        private String startTime; 
        private java.util.List<String> wyIds; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAICallDetailsRequest request) {
            super(request);
            this.bizType = request.bizType;
            this.endTime = request.endTime;
            this.gatewayRegion = request.gatewayRegion;
            this.modelId = request.modelId;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.searchRequestId = request.searchRequestId;
            this.startTime = request.startTime;
            this.wyIds = request.wyIds;
        } 

        /**
         * <p>The business edition. Valid values:</p>
         * <ul>
         * <li>ENTERPRISE or 1: Enterprise Edition.</li>
         * <li>BUSINESS or 20: Business Edition.
         * If this parameter is not specified, the default value is Enterprise Edition.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder bizType(String bizType) {
            this.putQueryParameter("BizType", bizType);
            this.bizType = bizType;
            return this;
        }

        /**
         * <p>The end time of the query, exclusive. Specify the time in the ISO 8601 standard with a time zone, accurate to seconds. The default value is the current time. The time must be later than StartTime and cannot be later than the current time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-06T00:00:00+08:00</p>
         */
        public Builder endTime(String endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The region for AI gateway logs. Supported regions include cn-shanghai (Shanghai), cn-hongkong (Hong Kong), ap-southeast-1 (Singapore), and us-east-1 (US East). The cn-hangzhou region is supported for compatibility, and queries are routed in the same way as cn-shanghai. If this parameter is not specified, the default value is cn-shanghai for the China site and ap-southeast-1 for the international site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder gatewayRegion(String gatewayRegion) {
            this.putQueryParameter("GatewayRegion", gatewayRegion);
            this.gatewayRegion = gatewayRegion;
            return this;
        }

        /**
         * <p>The ID of the requested model during the invocation for exact match. Fuzzy match is not supported. This ID may be different from the actual executed model Model returned in the response. If this parameter is not specified or is left empty, no filtering is performed. The value can be up to 128 characters in length and cannot contain control characters or vertical bars.</p>
         * 
         * <strong>example:</strong>
         * <p>example-model</p>
         */
        public Builder modelId(String modelId) {
            this.putQueryParameter("ModelId", modelId);
            this.modelId = modelId;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1. The product of PageNumber and PageSize cannot exceed 1,000,000.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 50. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The model invocation request ID for exact match. This ID is different from the RequestId of the current API operation. If this parameter is not specified or is left empty, no filtering is performed. The value can be up to 128 characters in length and cannot contain control characters or vertical bars. This filter condition is combined with other filter conditions by using the AND operator.</p>
         * 
         * <strong>example:</strong>
         * <p>model-call-example-001</p>
         */
        public Builder searchRequestId(String searchRequestId) {
            this.putQueryParameter("SearchRequestId", searchRequestId);
            this.searchRequestId = searchRequestId;
            return this;
        }

        /**
         * <p>The start time of the query, inclusive. Specify the time in the ISO 8601 format with a time zone, accurate to seconds. The default value is 00:00:00 of the current day in UTC+8. The time cannot be earlier than three calendar months before the current time, and the query time range cannot exceed 30 days.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-05T00:00:00+08:00</p>
         */
        public Builder startTime(String startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The list of user IDs. You can specify up to 50 user IDs. If this parameter is not specified or an empty array is passed, no filtering is performed. The user IDs in the list are combined by using the OR operator, and this condition is combined with other filter conditions by using the AND operator.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;wy-example-001&quot;]</p>
         */
        public Builder wyIds(java.util.List<String> wyIds) {
            this.putQueryParameter("WyIds", wyIds);
            this.wyIds = wyIds;
            return this;
        }

        @Override
        public DescribeAICallDetailsRequest build() {
            return new DescribeAICallDetailsRequest(this);
        } 

    } 

}
