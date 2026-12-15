// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link GetResourceRecordRequest} extends {@link RequestModel}
 *
 * <p>GetResourceRecordRequest</p>
 */
public class GetResourceRecordRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("resourceName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 3)
    private String resourceName;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("recordId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 256, minLength = 1)
    private String recordId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includeSystemRecords")
    private Boolean includeSystemRecords;

    private GetResourceRecordRequest(Builder builder) {
        super(builder);
        this.resourceName = builder.resourceName;
        this.recordId = builder.recordId;
        this.includeSystemRecords = builder.includeSystemRecords;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetResourceRecordRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resourceName
     */
    public String getResourceName() {
        return this.resourceName;
    }

    /**
     * @return recordId
     */
    public String getRecordId() {
        return this.recordId;
    }

    /**
     * @return includeSystemRecords
     */
    public Boolean getIncludeSystemRecords() {
        return this.includeSystemRecords;
    }

    public static final class Builder extends Request.Builder<GetResourceRecordRequest, Builder> {
        private String resourceName; 
        private String recordId; 
        private Boolean includeSystemRecords; 

        private Builder() {
            super();
        } 

        private Builder(GetResourceRecordRequest request) {
            super(request);
            this.resourceName = request.resourceName;
            this.recordId = request.recordId;
            this.includeSystemRecords = request.includeSystemRecords;
        } 

        /**
         * <p>The resource name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sls.alert.user</p>
         */
        public Builder resourceName(String resourceName) {
            this.putPathParameter("resourceName", resourceName);
            this.resourceName = resourceName;
            return this;
        }

        /**
         * <p>The record ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>record-001</p>
         */
        public Builder recordId(String recordId) {
            this.putPathParameter("recordId", recordId);
            this.recordId = recordId;
            return this;
        }

        /**
         * <p>Specifies whether to allow retrieving system built-in records.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeSystemRecords(Boolean includeSystemRecords) {
            this.putQueryParameter("includeSystemRecords", includeSystemRecords);
            this.includeSystemRecords = includeSystemRecords;
            return this;
        }

        @Override
        public GetResourceRecordRequest build() {
            return new GetResourceRecordRequest(this);
        } 

    } 

}
