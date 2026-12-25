// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link DeleteMissionRequest} extends {@link RequestModel}
 *
 * <p>DeleteMissionRequest</p>
 */
public class DeleteMissionRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    private DeleteMissionRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteMissionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    public static final class Builder extends Request.Builder<DeleteMissionRequest, Builder> {
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(DeleteMissionRequest request) {
            super(request);
            this.name = request.name;
        } 

        /**
         * <p>The name of the mission to delete. Specify the name used when creating the mission. The name must start with a lowercase letter or a digit, and can contain only lowercase letters, digits, underscores (<code>_</code>), and hyphens (<code>-</code>). It can be up to 64 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-mission</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        @Override
        public DeleteMissionRequest build() {
            return new DeleteMissionRequest(this);
        } 

    } 

}
