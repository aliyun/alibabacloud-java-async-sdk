// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ice20201109.models;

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
 * {@link DeleteCustomizedVoiceRequest} extends {@link RequestModel}
 *
 * <p>DeleteCustomizedVoiceRequest</p>
 */
public class DeleteCustomizedVoiceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VoiceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String voiceId;

    private DeleteCustomizedVoiceRequest(Builder builder) {
        super(builder);
        this.voiceId = builder.voiceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteCustomizedVoiceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return voiceId
     */
    public String getVoiceId() {
        return this.voiceId;
    }

    public static final class Builder extends Request.Builder<DeleteCustomizedVoiceRequest, Builder> {
        private String voiceId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteCustomizedVoiceRequest request) {
            super(request);
            this.voiceId = request.voiceId;
        } 

        /**
         * <p>The ID of the voice clone to delete.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Voice-HHbRLBAlZ</p>
         */
        public Builder voiceId(String voiceId) {
            this.putQueryParameter("VoiceId", voiceId);
            this.voiceId = voiceId;
            return this;
        }

        @Override
        public DeleteCustomizedVoiceRequest build() {
            return new DeleteCustomizedVoiceRequest(this);
        } 

    } 

}
