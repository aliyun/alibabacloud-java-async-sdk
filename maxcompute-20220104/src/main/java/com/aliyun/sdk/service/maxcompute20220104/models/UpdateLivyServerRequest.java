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
 * {@link UpdateLivyServerRequest} extends {@link RequestModel}
 *
 * <p>UpdateLivyServerRequest</p>
 */
public class UpdateLivyServerRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("livyServerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String livyServerName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("errMsg")
    private String errMsg;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private UpdateLivyServerRequest(Builder builder) {
        super(builder);
        this.livyServerName = builder.livyServerName;
        this.errMsg = builder.errMsg;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateLivyServerRequest create() {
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

    /**
     * @return errMsg
     */
    public String getErrMsg() {
        return this.errMsg;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<UpdateLivyServerRequest, Builder> {
        private String livyServerName; 
        private String errMsg; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(UpdateLivyServerRequest request) {
            super(request);
            this.livyServerName = request.livyServerName;
            this.errMsg = request.errMsg;
            this.status = request.status;
        } 

        /**
         * <p>The name of the Livy server to update.</p>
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

        /**
         * <p>The failure cause recorded when the target state is Failed.</p>
         * 
         * <strong>example:</strong>
         * <p>Livy server startup failed.</p>
         */
        public Builder errMsg(String errMsg) {
            this.putBodyParameter("errMsg", errMsg);
            this.errMsg = errMsg;
            return this;
        }

        /**
         * <p>The target state. Terminated indicates stopping the server, Restarting indicates restarting the server, and Failed indicates marking the server as failed. Only servers in the Terminated or Failed state can be restarted.</p>
         * 
         * <strong>example:</strong>
         * <p>Terminated</p>
         */
        public Builder status(String status) {
            this.putBodyParameter("status", status);
            this.status = status;
            return this;
        }

        @Override
        public UpdateLivyServerRequest build() {
            return new UpdateLivyServerRequest(this);
        } 

    } 

}
