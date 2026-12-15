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
 * {@link UpsertResourceRecordRequest} extends {@link RequestModel}
 *
 * <p>UpsertResourceRecordRequest</p>
 */
public class UpsertResourceRecordRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("resourceName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 3)
    private String resourceName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("records")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<ResourceRecord> records;

    private UpsertResourceRecordRequest(Builder builder) {
        super(builder);
        this.resourceName = builder.resourceName;
        this.records = builder.records;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpsertResourceRecordRequest create() {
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
     * @return records
     */
    public java.util.List<ResourceRecord> getRecords() {
        return this.records;
    }

    public static final class Builder extends Request.Builder<UpsertResourceRecordRequest, Builder> {
        private String resourceName; 
        private java.util.List<ResourceRecord> records; 

        private Builder() {
            super();
        } 

        private Builder(UpsertResourceRecordRequest request) {
            super(request);
            this.resourceName = request.resourceName;
            this.records = request.records;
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
         * <p>The list of records to write. A maximum of 200 records can be written at a time. If no ID is specified for a record, the server automatically generates one.</p>
         * <p>This parameter is required.</p>
         */
        public Builder records(java.util.List<ResourceRecord> records) {
            this.putBodyParameter("records", records);
            this.records = records;
            return this;
        }

        @Override
        public UpsertResourceRecordRequest build() {
            return new UpsertResourceRecordRequest(this);
        } 

    } 

}
