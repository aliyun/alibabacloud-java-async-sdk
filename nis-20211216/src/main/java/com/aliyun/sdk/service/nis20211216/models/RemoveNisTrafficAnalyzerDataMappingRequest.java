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
 * {@link RemoveNisTrafficAnalyzerDataMappingRequest} extends {@link RequestModel}
 *
 * <p>RemoveNisTrafficAnalyzerDataMappingRequest</p>
 */
public class RemoveNisTrafficAnalyzerDataMappingRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MappingId")
    private String mappingId;

    private RemoveNisTrafficAnalyzerDataMappingRequest(Builder builder) {
        super(builder);
        this.dryRun = builder.dryRun;
        this.mappingId = builder.mappingId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveNisTrafficAnalyzerDataMappingRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return mappingId
     */
    public String getMappingId() {
        return this.mappingId;
    }

    public static final class Builder extends Request.Builder<RemoveNisTrafficAnalyzerDataMappingRequest, Builder> {
        private Boolean dryRun; 
        private String mappingId; 

        private Builder() {
            super();
        } 

        private Builder(RemoveNisTrafficAnalyzerDataMappingRequest request) {
            super(request);
            this.dryRun = request.dryRun;
            this.mappingId = request.mappingId;
        } 

        /**
         * DryRun.
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * MappingId.
         */
        public Builder mappingId(String mappingId) {
            this.putQueryParameter("MappingId", mappingId);
            this.mappingId = mappingId;
            return this;
        }

        @Override
        public RemoveNisTrafficAnalyzerDataMappingRequest build() {
            return new RemoveNisTrafficAnalyzerDataMappingRequest(this);
        } 

    } 

}
