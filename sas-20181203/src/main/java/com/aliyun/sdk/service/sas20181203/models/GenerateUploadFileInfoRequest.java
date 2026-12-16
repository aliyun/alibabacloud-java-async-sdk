// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GenerateUploadFileInfoRequest} extends {@link RequestModel}
 *
 * <p>GenerateUploadFileInfoRequest</p>
 */
public class GenerateUploadFileInfoRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private GenerateUploadFileInfoRequest(Builder builder) {
        super(builder);
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GenerateUploadFileInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<GenerateUploadFileInfoRequest, Builder> {
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(GenerateUploadFileInfoRequest request) {
            super(request);
            this.type = request.type;
        } 

        /**
         * <p>The upload type. Default value: <strong>Feedback</strong>. Valid values:</p>
         * <ul>
         * <li><strong>Feedback</strong>: Feedback upload.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Feedback</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public GenerateUploadFileInfoRequest build() {
            return new GenerateUploadFileInfoRequest(this);
        } 

    } 

}
