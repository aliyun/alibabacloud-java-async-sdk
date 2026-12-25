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
 * {@link PutIncidentCommandRequest} extends {@link RequestModel}
 *
 * <p>PutIncidentCommandRequest</p>
 */
public class PutIncidentCommandRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("uuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private String uuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("commandContent")
    @com.aliyun.core.annotation.Validation(required = true)
    private String commandContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("session")
    private String session;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("token")
    @com.aliyun.core.annotation.Validation(required = true)
    private String token;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private PutIncidentCommandRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.uuid = builder.uuid;
        this.commandContent = builder.commandContent;
        this.session = builder.session;
        this.token = builder.token;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PutIncidentCommandRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    /**
     * @return commandContent
     */
    public String getCommandContent() {
        return this.commandContent;
    }

    /**
     * @return session
     */
    public String getSession() {
        return this.session;
    }

    /**
     * @return token
     */
    public String getToken() {
        return this.token;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<PutIncidentCommandRequest, Builder> {
        private String regionId; 
        private String uuid; 
        private String commandContent; 
        private String session; 
        private String token; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(PutIncidentCommandRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.uuid = request.uuid;
            this.commandContent = request.commandContent;
            this.session = request.session;
            this.token = request.token;
            this.workspace = request.workspace;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The event ID. When executing a handling or query command for a single event, specify the ID of the event (<code>incidentUuid</code>).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>incident-0123456789abcdefghijklmno3-1j8abcde0</p>
         */
        public Builder uuid(String uuid) {
            this.putPathParameter("uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        /**
         * <p>The event command passed as a JSON string. The <code>command</code> field specifies the operation to execute. For example, <code>CLAIM</code> indicates claiming an event. Other fields depend on the selected command. When constructing an HTTP query string directly, URL-encode this value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;command&quot;:&quot;CLAIM&quot;}</p>
         */
        public Builder commandContent(String commandContent) {
            this.putQueryParameter("commandContent", commandContent);
            this.commandContent = commandContent;
            return this;
        }

        /**
         * <p>The session JWT of the event handling page. This value is obtained from the <code>sessionId</code> parameter in the page URL and is used to identify the calling user and the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>[REDACTED JWT]</p>
         */
        public Builder session(String session) {
            this.putQueryParameter("session", session);
            this.session = session;
            return this;
        }

        /**
         * <p>The operation JWT used for event handling. When executing regular event commands, use an unexpired token that is issued after logon and matches the current calling identity.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[REDACTED JWT]</p>
         */
        public Builder token(String token) {
            this.putQueryParameter("token", token);
            this.token = token;
            return this;
        }

        /**
         * <p>The CloudMonitor workspace ID. When calling this operation from the console, pass the ID of the workspace to which the target event belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-1234567890123456-cn-hangzhou</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public PutIncidentCommandRequest build() {
            return new PutIncidentCommandRequest(this);
        } 

    } 

}
