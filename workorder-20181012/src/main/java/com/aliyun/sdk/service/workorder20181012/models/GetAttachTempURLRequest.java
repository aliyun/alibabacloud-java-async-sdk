// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.workorder20181012.models;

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
 * {@link GetAttachTempURLRequest} extends {@link RequestModel}
 *
 * <p>GetAttachTempURLRequest</p>
 */
public class GetAttachTempURLRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AttachId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String attachId;

    private GetAttachTempURLRequest(Builder builder) {
        super(builder);
        this.attachId = builder.attachId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAttachTempURLRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return attachId
     */
    public String getAttachId() {
        return this.attachId;
    }

    public static final class Builder extends Request.Builder<GetAttachTempURLRequest, Builder> {
        private String attachId; 

        private Builder() {
            super();
        } 

        private Builder(GetAttachTempURLRequest request) {
            super(request);
            this.attachId = request.attachId;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder attachId(String attachId) {
            this.putQueryParameter("AttachId", attachId);
            this.attachId = attachId;
            return this;
        }

        @Override
        public GetAttachTempURLRequest build() {
            return new GetAttachTempURLRequest(this);
        } 

    } 

}
