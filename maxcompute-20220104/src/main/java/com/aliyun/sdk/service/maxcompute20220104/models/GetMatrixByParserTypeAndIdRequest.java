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
 * {@link GetMatrixByParserTypeAndIdRequest} extends {@link RequestModel}
 *
 * <p>GetMatrixByParserTypeAndIdRequest</p>
 */
public class GetMatrixByParserTypeAndIdRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("instance")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instance;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("parserType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String parserType;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("matrixItem")
    @com.aliyun.core.annotation.Validation(required = true)
    private String matrixItem;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("accessId")
    private String accessId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("accessKey")
    private String accessKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("authType")
    private String authType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("extendParams")
    private java.util.Map<String, String> extendParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("h")
    private String h;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("projectName")
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("subkeys")
    private java.util.List<String> subkeys;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("token")
    private String token;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("yunKp")
    private String yunKp;

    private GetMatrixByParserTypeAndIdRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.instance = builder.instance;
        this.parserType = builder.parserType;
        this.matrixItem = builder.matrixItem;
        this.accessId = builder.accessId;
        this.accessKey = builder.accessKey;
        this.authType = builder.authType;
        this.extendParams = builder.extendParams;
        this.h = builder.h;
        this.instanceId = builder.instanceId;
        this.projectName = builder.projectName;
        this.subkeys = builder.subkeys;
        this.token = builder.token;
        this.yunKp = builder.yunKp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMatrixByParserTypeAndIdRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return instance
     */
    public String getInstance() {
        return this.instance;
    }

    /**
     * @return parserType
     */
    public String getParserType() {
        return this.parserType;
    }

    /**
     * @return matrixItem
     */
    public String getMatrixItem() {
        return this.matrixItem;
    }

    /**
     * @return accessId
     */
    public String getAccessId() {
        return this.accessId;
    }

    /**
     * @return accessKey
     */
    public String getAccessKey() {
        return this.accessKey;
    }

    /**
     * @return authType
     */
    public String getAuthType() {
        return this.authType;
    }

    /**
     * @return extendParams
     */
    public java.util.Map<String, String> getExtendParams() {
        return this.extendParams;
    }

    /**
     * @return h
     */
    public String getH() {
        return this.h;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return subkeys
     */
    public java.util.List<String> getSubkeys() {
        return this.subkeys;
    }

    /**
     * @return token
     */
    public String getToken() {
        return this.token;
    }

    /**
     * @return yunKp
     */
    public String getYunKp() {
        return this.yunKp;
    }

    public static final class Builder extends Request.Builder<GetMatrixByParserTypeAndIdRequest, Builder> {
        private String project; 
        private String instance; 
        private String parserType; 
        private String matrixItem; 
        private String accessId; 
        private String accessKey; 
        private String authType; 
        private java.util.Map<String, String> extendParams; 
        private String h; 
        private String instanceId; 
        private String projectName; 
        private java.util.List<String> subkeys; 
        private String token; 
        private String yunKp; 

        private Builder() {
            super();
        } 

        private Builder(GetMatrixByParserTypeAndIdRequest request) {
            super(request);
            this.project = request.project;
            this.instance = request.instance;
            this.parserType = request.parserType;
            this.matrixItem = request.matrixItem;
            this.accessId = request.accessId;
            this.accessKey = request.accessKey;
            this.authType = request.authType;
            this.extendParams = request.extendParams;
            this.h = request.h;
            this.instanceId = request.instanceId;
            this.projectName = request.projectName;
            this.subkeys = request.subkeys;
            this.token = request.token;
            this.yunKp = request.yunKp;
        } 

        /**
         * <p>The name of the MaxCompute project to which the job instance belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_project</p>
         */
        public Builder project(String project) {
            this.putPathParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The ID of the job instance to query.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20250101000000000g0000000001</p>
         */
        public Builder instance(String instance) {
            this.putPathParameter("instance", instance);
            this.instance = instance;
            return this;
        }

        /**
         * <p>The type of the parser used for the data item.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sql</p>
         */
        public Builder parserType(String parserType) {
            this.putPathParameter("parserType", parserType);
            this.parserType = parserType;
            return this;
        }

        /**
         * <p>The identifier of the data item to query. The logviewResult and fuxisensor items are queried by using GetErrorMsg and GetFuxiSensor, respectively.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>instancebasic</p>
         */
        public Builder matrixItem(String matrixItem) {
            this.putPathParameter("matrixItem", matrixItem);
            this.matrixItem = matrixItem;
            return this;
        }

        /**
         * <p>The legacy authentication parameter. You do not need to specify an AccessKey ID in this field for the current operation.</p>
         * 
         * <strong>example:</strong>
         * <p>accessId</p>
         */
        public Builder accessId(String accessId) {
            this.putQueryParameter("accessId", accessId);
            this.accessId = accessId;
            return this;
        }

        /**
         * <p>The legacy authentication parameter. You do not need to specify an AccessKey secret in this field for the current operation.</p>
         * 
         * <strong>example:</strong>
         * <p>accessKey</p>
         */
        public Builder accessKey(String accessKey) {
            this.putQueryParameter("accessKey", accessKey);
            this.accessKey = accessKey;
            return this;
        }

        /**
         * <p>The legacy authentication parameter. This parameter is optional because the current operation uses the request identity to access the job instance.</p>
         * 
         * <strong>example:</strong>
         * <p>BEARER_TOKEN</p>
         */
        public Builder authType(String authType) {
            this.putQueryParameter("authType", authType);
            this.authType = authType;
            return this;
        }

        /**
         * <p>The extended query parameters. Use a JSON object where both keys and values are strings. If omitted, an empty object is used.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder extendParams(java.util.Map<String, String> extendParams) {
            String extendParamsShrink = shrink(extendParams, "extendParams", "json");
            this.putQueryParameter("extendParams", extendParamsShrink);
            this.extendParams = extendParams;
            return this;
        }

        /**
         * <p>The MaxCompute service registration endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://service.cn-hangzhou.maxcompute.aliyun.com/api">https://service.cn-hangzhou.maxcompute.aliyun.com/api</a></p>
         */
        public Builder h(String h) {
            this.putQueryParameter("h", h);
            this.h = h;
            return this;
        }

        /**
         * <p>The instance ID. This query parameter is optional because the value is obtained from the instance path parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>20261204000000000example</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("instanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The project name. This query parameter is optional because the value is obtained from the project path parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder projectName(String projectName) {
            this.putQueryParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The list of subkeys used by the selected LogView data item. If omitted, an empty list is used.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder subkeys(java.util.List<String> subkeys) {
            String subkeysShrink = shrink(subkeys, "subkeys", "json");
            this.putQueryParameter("subkeys", subkeysShrink);
            this.subkeys = subkeys;
            return this;
        }

        /**
         * <p>The legacy authentication parameter. You do not need to specify a token in this field for the current operation.</p>
         * 
         * <strong>example:</strong>
         * <p>token</p>
         */
        public Builder token(String token) {
            this.putQueryParameter("token", token);
            this.token = token;
            return this;
        }

        /**
         * <p>The legacy account identifier. This parameter is optional because the current operation uses the request identity.</p>
         * 
         * <strong>example:</strong>
         * <p>yunKp</p>
         */
        public Builder yunKp(String yunKp) {
            this.putQueryParameter("yunKp", yunKp);
            this.yunKp = yunKp;
            return this;
        }

        @Override
        public GetMatrixByParserTypeAndIdRequest build() {
            return new GetMatrixByParserTypeAndIdRequest(this);
        } 

    } 

}
