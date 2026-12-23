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
 * {@link ModifyNisTrafficAnalyzerDataMappingResponseBody} extends {@link TeaModel}
 *
 * <p>ModifyNisTrafficAnalyzerDataMappingResponseBody</p>
 */
public class ModifyNisTrafficAnalyzerDataMappingResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MappingId")
    private String mappingId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ModifyNisTrafficAnalyzerDataMappingResponseBody(Builder builder) {
        this.mappingId = builder.mappingId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyNisTrafficAnalyzerDataMappingResponseBody create() {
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String mappingId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ModifyNisTrafficAnalyzerDataMappingResponseBody model) {
            this.mappingId = model.mappingId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the data source mapping involved in this operation.</p>
         * 
         * <strong>example:</strong>
         * <p>dm-1234567890abcdef****</p>
         */
        public Builder mappingId(String mappingId) {
            this.mappingId = mappingId;
            return this;
        }

        /**
         * <p>The ID of the request. You can use the ID to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>11111111-2222-3333-4444-555555555555</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ModifyNisTrafficAnalyzerDataMappingResponseBody build() {
            return new ModifyNisTrafficAnalyzerDataMappingResponseBody(this);
        } 

    } 

}
