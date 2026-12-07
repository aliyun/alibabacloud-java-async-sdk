// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link GetOrCreateAgwBindTokenRequest} extends {@link RequestModel}
 *
 * <p>GetOrCreateAgwBindTokenRequest</p>
 */
public class GetOrCreateAgwBindTokenRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MainBizType")
    private String mainBizType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TerminalGroupId")
    private String terminalGroupId;

    private GetOrCreateAgwBindTokenRequest(Builder builder) {
        super(builder);
        this.mainBizType = builder.mainBizType;
        this.terminalGroupId = builder.terminalGroupId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetOrCreateAgwBindTokenRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return mainBizType
     */
    public String getMainBizType() {
        return this.mainBizType;
    }

    /**
     * @return terminalGroupId
     */
    public String getTerminalGroupId() {
        return this.terminalGroupId;
    }

    public static final class Builder extends Request.Builder<GetOrCreateAgwBindTokenRequest, Builder> {
        private String mainBizType; 
        private String terminalGroupId; 

        private Builder() {
            super();
        } 

        private Builder(GetOrCreateAgwBindTokenRequest request) {
            super(request);
            this.mainBizType = request.mainBizType;
            this.terminalGroupId = request.terminalGroupId;
        } 

        /**
         * <p>The main business type.</p>
         * 
         * <strong>example:</strong>
         * <p>enterprise</p>
         */
        public Builder mainBizType(String mainBizType) {
            this.putBodyParameter("MainBizType", mainBizType);
            this.mainBizType = mainBizType;
            return this;
        }

        /**
         * <p>The ID of the terminal group.</p>
         * 
         * <strong>example:</strong>
         * <p>tg-example</p>
         */
        public Builder terminalGroupId(String terminalGroupId) {
            this.putBodyParameter("TerminalGroupId", terminalGroupId);
            this.terminalGroupId = terminalGroupId;
            return this;
        }

        @Override
        public GetOrCreateAgwBindTokenRequest build() {
            return new GetOrCreateAgwBindTokenRequest(this);
        } 

    } 

}
