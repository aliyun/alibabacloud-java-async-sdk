// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link DeleteBackupClientResourceRequest} extends {@link RequestModel}
 *
 * <p>DeleteBackupClientResourceRequest</p>
 */
public class DeleteBackupClientResourceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientIds")
    @Deprecated
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.Map<String, ?> clientIds;

    private DeleteBackupClientResourceRequest(Builder builder) {
        super(builder);
        this.clientIds = builder.clientIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteBackupClientResourceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientIds
     */
    public java.util.Map<String, ?> getClientIds() {
        return this.clientIds;
    }

    public static final class Builder extends Request.Builder<DeleteBackupClientResourceRequest, Builder> {
        private java.util.Map<String, ?> clientIds; 

        private Builder() {
            super();
        } 

        private Builder(DeleteBackupClientResourceRequest request) {
            super(request);
            this.clientIds = request.clientIds;
        } 

        /**
         * <p>The list of client IDs. You can specify up to 100 client IDs. The actual data type of this parameter is a list of strings. Specify the value in JSON array format, such as [&quot;c-xxx1&quot;,&quot;c-xxx2&quot;]. If you specify the value in object format, a BadRequest error is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;c-********&quot;]</p>
         */
        public Builder clientIds(java.util.Map<String, ?> clientIds) {
            String clientIdsShrink = shrink(clientIds, "ClientIds", "json");
            this.putQueryParameter("ClientIds", clientIdsShrink);
            this.clientIds = clientIds;
            return this;
        }

        @Override
        public DeleteBackupClientResourceRequest build() {
            return new DeleteBackupClientResourceRequest(this);
        } 

    } 

}
