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
 * {@link ModifyNisTrafficAnalyzerDataMappingRequest} extends {@link RequestModel}
 *
 * <p>ModifyNisTrafficAnalyzerDataMappingRequest</p>
 */
public class ModifyNisTrafficAnalyzerDataMappingRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MappingId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String mappingId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MappingName")
    @com.aliyun.core.annotation.Validation(maxLength = 100)
    private String mappingName;

    private ModifyNisTrafficAnalyzerDataMappingRequest(Builder builder) {
        super(builder);
        this.mappingId = builder.mappingId;
        this.mappingName = builder.mappingName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyNisTrafficAnalyzerDataMappingRequest create() {
        return builder().build();
    }

@Override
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

    public static final class Builder extends Request.Builder<ModifyNisTrafficAnalyzerDataMappingRequest, Builder> {
        private String mappingId; 
        private String mappingName; 

        private Builder() {
            super();
        } 

        private Builder(ModifyNisTrafficAnalyzerDataMappingRequest request) {
            super(request);
            this.mappingId = request.mappingId;
            this.mappingName = request.mappingName;
        } 

        /**
         * <p>The ID of the data source mapping to be modified. You can obtain the ID by calling ListNisTrafficAnalyzerDataMappings.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dm-1234567890abcdef****</p>
         */
        public Builder mappingId(String mappingId) {
            this.putQueryParameter("MappingId", mappingId);
            this.mappingId = mappingId;
            return this;
        }

        /**
         * <p>The new name of the mapping. If this parameter is omitted, is an empty string, or contains only whitespace characters, the original name remains unchanged. You cannot use these values to clear the name.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-flowlog-production</p>
         */
        public Builder mappingName(String mappingName) {
            this.putQueryParameter("MappingName", mappingName);
            this.mappingName = mappingName;
            return this;
        }

        @Override
        public ModifyNisTrafficAnalyzerDataMappingRequest build() {
            return new ModifyNisTrafficAnalyzerDataMappingRequest(this);
        } 

    } 

}
