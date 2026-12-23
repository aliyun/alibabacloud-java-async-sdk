// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nis20211216.models;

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
 * {@link AddNisTrafficAnalyzerDataMappingResponseBody} extends {@link TeaModel}
 *
 * <p>AddNisTrafficAnalyzerDataMappingResponseBody</p>
 */
public class AddNisTrafficAnalyzerDataMappingResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MappingId")
    private String mappingId;

    @com.aliyun.core.annotation.NameInMap("MappingName")
    private String mappingName;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TrafficAnalyzerId")
    private String trafficAnalyzerId;

    private AddNisTrafficAnalyzerDataMappingResponseBody(Builder builder) {
        this.mappingId = builder.mappingId;
        this.mappingName = builder.mappingName;
        this.requestId = builder.requestId;
        this.trafficAnalyzerId = builder.trafficAnalyzerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddNisTrafficAnalyzerDataMappingResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return mappingId
     */
    public String getMappingId() {
        return this.mappingId;
    }

    /**
     * @return mappingName
     */
    public String getMappingName() {
        return this.mappingName;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return trafficAnalyzerId
     */
    public String getTrafficAnalyzerId() {
        return this.trafficAnalyzerId;
    }

    public static final class Builder {
        private String mappingId; 
        private String mappingName; 
        private String requestId; 
        private String trafficAnalyzerId; 

        private Builder() {
        } 

        private Builder(AddNisTrafficAnalyzerDataMappingResponseBody model) {
            this.mappingId = model.mappingId;
            this.mappingName = model.mappingName;
            this.requestId = model.requestId;
            this.trafficAnalyzerId = model.trafficAnalyzerId;
        } 

        /**
         * <p>新建的数据源映射 ID。后续修改或移除映射时使用。</p>
         * 
         * <strong>example:</strong>
         * <p>dm-1234567890abcdef****</p>
         */
        public Builder mappingId(String mappingId) {
            this.mappingId = mappingId;
            return this;
        }

        /**
         * <p>数据源映射的名称。</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-flowlog-main</p>
         */
        public Builder mappingName(String mappingName) {
            this.mappingName = mappingName;
            return this;
        }

        /**
         * <p>本次请求的 ID，用于定位调用问题。</p>
         * 
         * <strong>example:</strong>
         * <p>11111111-2222-3333-4444-555555555555</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>该映射关联的流量分析器 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>nta-e821ed6cdb504a4e****</p>
         */
        public Builder trafficAnalyzerId(String trafficAnalyzerId) {
            this.trafficAnalyzerId = trafficAnalyzerId;
            return this;
        }

        public AddNisTrafficAnalyzerDataMappingResponseBody build() {
            return new AddNisTrafficAnalyzerDataMappingResponseBody(this);
        } 

    } 

}
