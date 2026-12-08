// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sophonsoar20220728.models;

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
 * {@link ModifyPlaybookInputOutputRequest} extends {@link RequestModel}
 *
 * <p>ModifyPlaybookInputOutputRequest</p>
 */
public class ModifyPlaybookInputOutputRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExeConfig")
    private String exeConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("InputParams")
    @com.aliyun.core.annotation.Validation(required = true)
    private String inputParams;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OutputParams")
    @com.aliyun.core.annotation.Validation(required = true)
    private String outputParams;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ParamType")
    private String paramType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PlaybookUuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private String playbookUuid;

    private ModifyPlaybookInputOutputRequest(Builder builder) {
        super(builder);
        this.exeConfig = builder.exeConfig;
        this.inputParams = builder.inputParams;
        this.lang = builder.lang;
        this.outputParams = builder.outputParams;
        this.paramType = builder.paramType;
        this.playbookUuid = builder.playbookUuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyPlaybookInputOutputRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return exeConfig
     */
    public String getExeConfig() {
        return this.exeConfig;
    }

    /**
     * @return inputParams
     */
    public String getInputParams() {
        return this.inputParams;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return outputParams
     */
    public String getOutputParams() {
        return this.outputParams;
    }

    /**
     * @return paramType
     */
    public String getParamType() {
        return this.paramType;
    }

    /**
     * @return playbookUuid
     */
    public String getPlaybookUuid() {
        return this.playbookUuid;
    }

    public static final class Builder extends Request.Builder<ModifyPlaybookInputOutputRequest, Builder> {
        private String exeConfig; 
        private String inputParams; 
        private String lang; 
        private String outputParams; 
        private String paramType; 
        private String playbookUuid; 

        private Builder() {
            super();
        } 

        private Builder(ModifyPlaybookInputOutputRequest request) {
            super(request);
            this.exeConfig = request.exeConfig;
            this.inputParams = request.inputParams;
            this.lang = request.lang;
            this.outputParams = request.outputParams;
            this.paramType = request.paramType;
            this.playbookUuid = request.playbookUuid;
        } 

        /**
         * <p>The execution method for the playbook. This parameter is in the JSONObject format.</p>
         */
        public Builder exeConfig(String exeConfig) {
            this.putBodyParameter("ExeConfig", exeConfig);
            this.exeConfig = exeConfig;
            return this;
        }

        /**
         * <p>The input parameter configuration for the playbook. This parameter is in the JSONArray format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[
         *     {
         *         &quot;typeName&quot;: &quot;String&quot;,
         *         &quot;dataClass&quot;: &quot;normal&quot;,
         *         &quot;dataType&quot;: &quot;String&quot;,
         *         &quot;description&quot;: &quot;period&quot;,
         *         &quot;example&quot;: &quot;&quot;,
         *         &quot;name&quot;: &quot;period&quot;,
         *         &quot;required&quot;: false
         *     }
         * ]</p>
         */
        public Builder inputParams(String inputParams) {
            this.putBodyParameter("InputParams", inputParams);
            this.inputParams = inputParams;
            return this;
        }

        /**
         * <p>The language of the request and response messages.</p>
         * <ul>
         * <li><p><strong>zh</strong> (default): Chinese</p>
         * </li>
         * <li><p><strong>en</strong>: English</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putBodyParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>Playbooks do not support output parameter configurations. This parameter is fixed to an empty value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder outputParams(String outputParams) {
            this.putBodyParameter("OutputParams", outputParams);
            this.outputParams = outputParams;
            return this;
        }

        /**
         * <p>The type of the input parameter for the playbook.</p>
         * <ul>
         * <li><p><strong>template-ip</strong>: IP request template.</p>
         * </li>
         * <li><p><strong>template-file</strong>: file request template.</p>
         * </li>
         * <li><p><strong>template-process</strong>: process request template.</p>
         * </li>
         * <li><p><strong>custom</strong>: custom parameter.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        public Builder paramType(String paramType) {
            this.putBodyParameter("ParamType", paramType);
            this.paramType = paramType;
            return this;
        }

        /**
         * <p>The UUID of the playbook.</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribePlaybooks~~">DescribePlaybooks</a> operation to obtain this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8baa6cff-319e-4ede-97bc-xxxxxxx</p>
         */
        public Builder playbookUuid(String playbookUuid) {
            this.putBodyParameter("PlaybookUuid", playbookUuid);
            this.playbookUuid = playbookUuid;
            return this;
        }

        @Override
        public ModifyPlaybookInputOutputRequest build() {
            return new ModifyPlaybookInputOutputRequest(this);
        } 

    } 

}
