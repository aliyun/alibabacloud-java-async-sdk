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
 * {@link UpdateResourceRecordRequest} extends {@link RequestModel}
 *
 * <p>UpdateResourceRecordRequest</p>
 */
public class UpdateResourceRecordRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("resourceName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 3)
    private String resourceName;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("recordId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 256, minLength = 1)
    private String recordId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private ResourceRecord body;

    private UpdateResourceRecordRequest(Builder builder) {
        super(builder);
        this.resourceName = builder.resourceName;
        this.recordId = builder.recordId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateResourceRecordRequest create() {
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
     * @return body
     */
    public ResourceRecord getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<UpdateResourceRecordRequest, Builder> {
        private String resourceName; 
        private String recordId; 
        private ResourceRecord body; 

        private Builder() {
            super();
        } 

        private Builder(UpdateResourceRecordRequest request) {
            super(request);
            this.resourceName = request.resourceName;
            this.recordId = request.recordId;
            this.body = request.body;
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
         * <p>The record ID. The ID in the request body is not used as a locator.</p>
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
         * <p>The updated resource record content.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(ResourceRecord body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        @Override
        public UpdateResourceRecordRequest build() {
            return new UpdateResourceRecordRequest(this);
        } 

    } 

}
