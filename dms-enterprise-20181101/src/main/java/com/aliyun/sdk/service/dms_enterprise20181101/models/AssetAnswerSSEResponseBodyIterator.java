// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

import com.aliyun.core.utils.ParseUtil;
import darabonba.core.sse.SSEResponseIterator;
import darabonba.core.TeaModel;
import darabonba.core.utils.CommonUtil;

import java.util.*;

public class AssetAnswerSSEResponseBodyIterator extends SSEResponseIterator<AssetAnswerSSEResponseBody> {

    AssetAnswerSSEResponseBodyIterator() {
    }

    public static AssetAnswerSSEResponseBodyIterator create() {
        return new AssetAnswerSSEResponseBodyIterator();
    }

    @Override
    protected AssetAnswerSSEResponseBody toModel(String data) {
        AssetAnswerSSEResponseBody result = AssetAnswerSSEResponseBody.create();
        Map<String, Object> object = CommonUtil.assertAsMap(ParseUtil.parseJSON(data));
        TeaModel.toModel(object, result);
        return result;
    }

}
