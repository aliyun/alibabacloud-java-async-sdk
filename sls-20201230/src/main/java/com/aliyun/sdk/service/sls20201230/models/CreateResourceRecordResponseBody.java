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
 * {@link CreateResourceRecordResponseBody} extends {@link TeaModel}
 *
 * <p>CreateResourceRecordResponseBody</p>
 */
public class CreateResourceRecordResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("id")
    private String id;

    private CreateResourceRecordResponseBody(Builder builder) {
        this.id = builder.id;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateResourceRecordResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    public static final class Builder {
        private String id; 

        private Builder() {
        } 

        private Builder(CreateResourceRecordResponseBody model) {
            this.id = model.id;
        } 

        /**
         * <p>The ID of the created record.</p>
         * 
         * <strong>example:</strong>
         * <p>record-001</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public CreateResourceRecordResponseBody build() {
            return new CreateResourceRecordResponseBody(this);
        } 

    } 

}
