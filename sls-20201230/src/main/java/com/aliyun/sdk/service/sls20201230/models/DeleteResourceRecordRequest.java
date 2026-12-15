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
 * {@link DeleteResourceRecordRequest} extends {@link RequestModel}
 *
 * <p>DeleteResourceRecordRequest</p>
 */
public class DeleteResourceRecordRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("resourceName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 3)
    private String resourceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ids")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ids;

    private DeleteResourceRecordRequest(Builder builder) {
        super(builder);
        this.resourceName = builder.resourceName;
        this.ids = builder.ids;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteResourceRecordRequest create() {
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
     * @return ids
     */
    public String getIds() {
        return this.ids;
    }

    public static final class Builder extends Request.Builder<DeleteResourceRecordRequest, Builder> {
        private String resourceName; 
        private String ids; 

        private Builder() {
            super();
        } 

        private Builder(DeleteResourceRecordRequest request) {
            super(request);
            this.resourceName = request.resourceName;
            this.ids = request.ids;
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
         * <p>The IDs of the records to delete. Separate multiple IDs with commas (,). You can specify up to 200 IDs at a time.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>record-001,record-002</p>
         */
        public Builder ids(String ids) {
            this.putQueryParameter("ids", ids);
            this.ids = ids;
            return this;
        }

        @Override
        public DeleteResourceRecordRequest build() {
            return new DeleteResourceRecordRequest(this);
        } 

    } 

}
