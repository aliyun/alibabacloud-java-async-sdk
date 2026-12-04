// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link DeleteLivyServerRequest} extends {@link RequestModel}
 *
 * <p>DeleteLivyServerRequest</p>
 */
public class DeleteLivyServerRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("livyServerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String livyServerName;

    private DeleteLivyServerRequest(Builder builder) {
        super(builder);
        this.livyServerName = builder.livyServerName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteLivyServerRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return livyServerName
     */
    public String getLivyServerName() {
        return this.livyServerName;
    }

    public static final class Builder extends Request.Builder<DeleteLivyServerRequest, Builder> {
        private String livyServerName; 

        private Builder() {
            super();
        } 

        private Builder(DeleteLivyServerRequest request) {
            super(request);
            this.livyServerName = request.livyServerName;
        } 

        /**
         * <p>The name of the Livy server to delete.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>livy-demo</p>
         */
        public Builder livyServerName(String livyServerName) {
            this.putPathParameter("livyServerName", livyServerName);
            this.livyServerName = livyServerName;
            return this;
        }

        @Override
        public DeleteLivyServerRequest build() {
            return new DeleteLivyServerRequest(this);
        } 

    } 

}
